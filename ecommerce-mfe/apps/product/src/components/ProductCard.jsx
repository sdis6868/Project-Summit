import React from "react";
import { Card, Tag } from "antd";
import { useNavigate } from "react-router-dom";

export default function ProductCard({ product, categoryId }) {
  const navigate = useNavigate();

  return (
    <Card
      hoverable
      cover={<img alt={product.productName} src={product.imgUrl || "/placeholder.png"} />}
      onClick={() => {
        if (categoryId) {
          navigate(`/categories/${categoryId}/${product.productId}`);
        }
      }}
    >
      <Card.Meta
        title={product.productName || "Unnamed Product"}
        description={product.category?.categoryName || ""}
      />
      <p style={{ marginTop: 8, fontWeight: 600 }}>
        ${product.price?.toFixed(2) || "0.00"}{" "}
        {product.discount ? <Tag color="red">{product.discount}% Off</Tag> : null}
      </p>
      {product.stockQuantity !== undefined && (
        <Tag color={product.stockQuantity > 0 ? "green" : "red"}>
          {product.stockQuantity > 0 ? "In Stock" : "Out of Stock"}
        </Tag>
      )}
    </Card>
  );
}
