import React, { useState, useEffect } from "react";
import { Row, Col, Pagination, Button, Spin, message } from "antd";
import { useParams, useNavigate } from "react-router-dom";
import ProductCard from "../components/ProductCard";
import "./css/CategoryPage.css";

const PAGE_SIZE = 12;

export default function CategoryProductsPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [products, setProducts] = useState([]);
  const [totalItems, setTotalItems] = useState(0);
  const [currentPage, setCurrentPage] = useState(1);
  const [loading, setLoading] = useState(false);

  const fetchProducts = async (categoryId, page, size) => {
    setLoading(true);
    const query = `
      query {
        getProductByCategory(categoryId: "${categoryId}", page: ${page}, size: ${size}) {
          status
          message
          data {
            productId
            productName
            price
            productDescription
            imgUrl
            discount
            stockQuantity
            category { categoryName }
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
      if (result.data?.getProductByCategory?.data) {
        setProducts(result.data.getProductByCategory.data);
        setTotalItems(result.data.getProductByCategory.data.length);
      } else {
        message.error(result.data?.getProductByCategory?.message || "Failed to fetch products");
      }
    } catch (err) {
      console.error("Fetch products error:", err);
      message.error("Something went wrong while fetching products");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (id) fetchProducts(id, currentPage, PAGE_SIZE);
  }, [id, currentPage]);

  if (loading) return <div style={{ textAlign: "center", marginTop: 50 }}><Spin size="large" /></div>;

  if (!products.length) return (
    <div style={{ textAlign: "center", marginTop: 50 }}>
      <h2>No products found</h2>
      <Button onClick={() => navigate("/categories")}>Back to Categories</Button>
    </div>
  );

  return (
    <div className="productpage-container">
      <Button style={{ marginBottom: 20 }} onClick={() => navigate("/categories")}>Back to Categories</Button>
      <Row gutter={[20, 20]} justify="center">
        {products.map((product) => (
          <Col xs={24} sm={12} md={8} lg={6} key={product.productId}>
            <ProductCard product={product} categoryId={id} />
          </Col>
        ))}
      </Row>
      {totalItems > PAGE_SIZE && (
        <div className="pagination-container">
          <Pagination current={currentPage} pageSize={PAGE_SIZE} total={totalItems} onChange={setCurrentPage} showSizeChanger={false} />
        </div>
      )}
    </div>
  );
}
