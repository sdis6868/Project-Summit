import React from "react";
import { Button } from "antd";
import "../../pages/css/CartPage.css";


export default function CartSummary({ cartItems, total }) {
  return (
    <div className="cart-summary">
      <div className="cart-total-text">
        Total ({cartItems.length} items): ${total.toFixed(2)}
      </div>
      <Button type="primary" size="large" className="cart-checkout-btn">
        Proceed to Checkout
      </Button>
    </div>
  );
}
