import React, { useState, useEffect } from "react";
import { useParams, useNavigate } from "react-router-dom";
import {
  Card,
  Button,
  Modal,
  Rate,
  InputNumber,
  Select,
  Tag,
  Row,
  Col,
  Spin,
} from "antd";
import { toast } from "react-toastify";
import "antd/dist/reset.css";
import "./css/ProductDetails.css";
import { useUser } from "main/UserContext";

export default function ProductDetailsPage() {
  const { id, productId } = useParams();
  const navigate = useNavigate();
  const {
    state: { user },
    dispatch,
    ACTIONS,
  } = useUser();

  const [product, setProduct] = useState(null);
  const [loading, setLoading] = useState(false);
  const [quantity, setQuantity] = useState(1);
  
  const fetchProduct = async () => {
    setLoading(true);
    const query = `
      query {
        getProductById(productId: "${productId}") {
          status
          message
          data {
            productId
            productName
            productDescription
            price
            discount
            imgUrl
            stockQuantity
            createdAt
            updatedAt
            supplierId
          }
        }
      }
    `;
    try {
      const res = await fetch("http://localhost:4000/", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ query }),
      });
      const result = await res.json();
      if (result.data?.getProductById?.data) {
        const productData = result.data.getProductById.data;

        setProduct(productData);
      } else {
        toast.error(result.data?.getProductById?.message || "Failed to fetch product");
      }
    } catch (err) {
      console.error(err);
      toast.error("Something went wrong while fetching product details");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProduct();
  }, [productId]);

  const handleAddToCart = async () => {

    const userId = user?.userId;
    if (!userId) {
      toast.error("Please log in to add products to cart");
      return;
    }

    const mutation = `
      mutation {
        addProduct(
          userId: "${userId}",
          input: {
            productId: "${product.productId}",
            productName: "${product.productName}",
            productDescription: "${product.productDescription}",
            price: ${product.price},
            quantity: ${quantity},
            imgUrl: "${product.imgUrl}"
          }
        ) {
          status
          message
          data {
            itemId
            productId
            productName
            productDescription
            price
            quantity
            imgUrl
            addedAt
          }
        }
      }
    `;

    try {
      const res = await fetch("http://localhost:4000/", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ query: mutation }),
      });

      const result = await res.json();
      const addProductResponse = result.data?.addProduct;

      if (result.errors && result.errors.length > 0) {
        const errorMsg = result.errors.map(e => e.message).join(", ");
        toast.error(errorMsg);
        console.error("GraphQL errors:", result.errors);
        return;
      }

      if (addProductResponse) {
        if (addProductResponse.status >= 200 && addProductResponse.status < 300) {
          toast.success(`${quantity} x ${product.productName} added to cart!`);
          dispatch({
            type: ACTIONS.ADD_TO_CART,
            payload: {
              id: product.productId,
              productName: product.productName,
              productDescription: product.productDescription,
              price: product.price,
              quantity,
              imgUrl: product.imgUrl,
            },
          });
        } else {
          toast.error(addProductResponse.message || "Failed to add product");
          console.error("Add product failed:", result);
        }
      } else {
        toast.error("Unexpected error from server");
        console.error("Unexpected response:", result);
      }
    } catch (err) {
      toast.error("Something went wrong while adding to cart");
      console.error(err);
    }
  };

  if (loading) {
    return (
      <div style={{ textAlign: "center", marginTop: 50 }}>
        <Spin size="large" />
      </div>
    );
  }

  if (!product) {
    return (
      <div style={{ textAlign: "center", marginTop: 50 }}>
        <h2>Product not found</h2>
        <Button onClick={() => navigate(`/categories/${id}`)}>Back to Category</Button>
      </div>
    );
  }

  return (
    <Modal
      open={true}
      footer={null}
      onCancel={() => navigate(`/categories/${id}`)}
      centered
      width={800}

    >
      <Row gutter={[0, 0]}>
          <Col xs={24} sm={24} md={10} className="product-image-col">
            {product.imgUrl ? (
              <img
                  src={product.imgUrl}
                  alt={product.productName}
                  className="product-image"
                  draggable={false}
                />
            ) : (
              <div style={{ height: 300, display: "flex", alignItems: "center", justifyContent: "center", background: "#f0f0f0" }}>
                Image not available
              </div>
            )}
          </Col>
          <Col xs={24} sm={24} md={14} className="product-info-col">
            <div className="product-info">
              <h2>{product.productName}</h2>
              <p>{product.productDescription}</p>
              <h3 className="price">
                ${product.price}{" "}
                {product.discount ? <Tag color="red">{product.discount}% Off</Tag> : null}
              </h3>
              {product.stockQuantity > 0 ? (
                <Tag color="green">In Stock</Tag>
              ) : (
                <Tag color="red">Out of Stock</Tag>
              )}
              

              <div className="purchase-section">
                <span>Quantity:</span>
                <InputNumber
                  min={1}
                  max={product.stockQuantity}
                  value={quantity}
                  onChange={setQuantity}
                  style={{ marginRight: 10 }}
                />
                <Button
                  type="primary"
                  disabled={product.stockQuantity === 0}
                  onClick={handleAddToCart}
                >
                  Add to Cart
                </Button>
              </div>
            </div>
          </Col>
        </Row>
    </Modal>
  );
}
