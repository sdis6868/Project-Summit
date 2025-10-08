import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { Spin, Button, toast } from "antd";
import { useUser } from "main/UserContext";
import {
  fetchCartItemsQuery,
  updateCartQuantityMutation,
  removeCartItemMutation,
  executeGraphQL,
} from "../api/cart";
import CartItemCard from "../components/Cart/CartItemCard";
import CartSummary from "../components/Cart/CartSummary";
import "./css/CartPage.css";

export default function CartPage() {
  const navigate = useNavigate();
  const {
    state: { user, cart },
    dispatch,
    ACTIONS,
  } = useUser();

  const [cartItems, setCartItems] = useState(cart || []);
  const [loading, setLoading] = useState(false);

  const updateCartState = (newCart) => {
    setCartItems(newCart);
    dispatch({ type: ACTIONS.UPDATE_USER, payload: { cart: newCart } });
  };

  const fetchCartItems = async () => {
    if (!user?.userId) return toast.error("Please log in to view your cart");
    setLoading(true);
    try {
      const data = await executeGraphQL(fetchCartItemsQuery(user.userId));
      const items = data?.getCartItems?.data || [];
      updateCartState(items);
    } catch (err) {
      console.error(err);
      toast.error(err.message || "Failed to fetch cart items");
    } finally {
      setLoading(false);
    }
  };

  const handleQuantityChange = async (itemId, newQty) => {
    try {
      const updatedCart = cartItems.map((item) =>
        item.itemId === itemId ? { ...item, quantity: newQty } : item
      );
      updateCartState(updatedCart);

      await executeGraphQL(updateCartQuantityMutation(user.userId, itemId, newQty));
    } catch (err) {
      console.error(err);
      toast.error(err.message || "Error updating quantity");
    }
  };

  const handleRemoveItem = async (itemId) => {
    try {
      await executeGraphQL(removeCartItemMutation(user.userId, itemId));
      const updatedCart = cartItems.filter((item) => item.itemId !== itemId);
      updateCartState(updatedCart);
      toast.success("Item removed from cart");
    } catch (err) {
      console.error(err);
      toast.error(err.message || "Error removing item");
    }
  };

  useEffect(() => {
    if (user?.userId) fetchCartItems();
  }, [user?.userId]);

  const calculateTotal = () =>
    cartItems.reduce((sum, item) => sum + item.price * item.quantity, 0);

  if (loading) return <div className="cart-loading"><Spin size="large" /></div>;
  if (cartItems.length === 0)
    return (
      <div className="cart-empty">
        <h2>Your cart is empty</h2>
        <Button onClick={() => navigate("/")}>Go to Home</Button>
      </div>
    );

  return (
    <div className="cart-page-container">
      {cartItems.map((item) => (
        <CartItemCard
          key={item.itemId}
          item={item}
          onQtyChange={handleQuantityChange}
          onRemove={handleRemoveItem}
        />
      ))}
      <CartSummary cartItems={cartItems} total={calculateTotal()} />
    </div>
  );
}
