import React from "react";
import { Card, Row, Col, InputNumber, Button, Tag } from "antd";
import "../../pages/css/CartPage.css";

export default function CartItemCard({ item, onQtyChange, onRemove }) {
  return (
    <Card className="cart-item-card">
      <Row gutter={16} align="middle">
        <Col xs={6} sm={4}>
          <img
            src={item.imgUrl || "/placeholder.png"}
            alt={item.productName}
            className="cart-item-image"
          />
        </Col>
        <Col xs={18} sm={20}>
          <h3 className="cart-item-name">{item.productName}</h3>
          <p className="cart-item-desc">{item.productDescription}</p>
          <div className="cart-item-footer">
            <Tag color="blue">${item.price}</Tag>
            <span className="cart-item-qty-label">Qty:</span>
            <InputNumber
              min={1}
              value={item.quantity}
              onChange={(value) => onQtyChange(item.itemId, value)}
              className="cart-item-qty-input"
            />
            <Button
              danger
              className="cart-item-remove"
              onClick={() => onRemove(item.itemId)}
            >
              Remove
            </Button>
          </div>
        </Col>
      </Row>
    </Card>
  );
}
