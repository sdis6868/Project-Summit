import React, { useState, useEffect } from "react";
import { Card, Row, Col, Pagination, Spin, Input, Select, Button } from "antd";
import { useNavigate } from "react-router-dom";
import { toast } from "react-toastify";
import { fetchCategoriesService, fetchSuppliersService, fetchFilteredProductsService } from "../services/categoryService";
import "./css/CategoryPage.css";
import ProductCard from "../components/ProductCard";

const { Search } = Input;
const { Option } = Select;
const PAGE_SIZE = 12;

export default function CategoryPage() {
  const [categories, setCategories] = useState([]);
  const [products, setProducts] = useState([]);
  const [suppliers, setSuppliers] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState(null);
  const [selectedSupplier, setSelectedSupplier] = useState(null);
  const [searchTerm, setSearchTerm] = useState("");
  const [totalItems, setTotalItems] = useState(0);
  const [currentPage, setCurrentPage] = useState(1);
  const [loading, setLoading] = useState(false);
  const [hasSearched, setHasSearched] = useState(false);

  const navigate = useNavigate();

  const loadCategories = async (page = 1) => {
    setLoading(true);
    const data = await fetchCategoriesService(page, PAGE_SIZE);
    if (data) {
      setCategories(data.categories || []);
      setTotalItems(data.totalItems || 0);
    } else {
      toast.error("Failed to fetch categories");
    }
    setLoading(false);
  };

  const loadSuppliers = async () => {
    const data = await fetchSuppliersService();
    setSuppliers(data || []);
  };

  const loadProducts = async (page = 1, search = "", category = null, supplier = null) => {
    if (!search && !category && !supplier) {
      setProducts([]);
      setHasSearched(false);
      return;
    }
    setLoading(true);
    const data = await fetchFilteredProductsService(page, PAGE_SIZE, search, category, supplier);
    if (data) {
      setProducts(data.products || []);
      setTotalItems(data.totalItems || 0);
    } else {
      setProducts([]);
      setTotalItems(0);
    }
    setLoading(false);
    setHasSearched(true);
  };

  useEffect(() => {
    loadCategories(currentPage);
    loadSuppliers();
  }, []);

  useEffect(() => {
    loadProducts(currentPage, searchTerm, selectedCategory, selectedSupplier);
  }, [currentPage, searchTerm, selectedCategory, selectedSupplier]);

  const handlePageChange = (page) => setCurrentPage(page);

  const handleCategoryClick = (category) => navigate(`/categories/${category.categoryId}`);

  const handleClearAll = () => {
    setSearchTerm("");
    setSelectedCategory(null);
    setSelectedSupplier(null);
    setProducts([]);
    setCurrentPage(1);
    setHasSearched(false);
  };

  return (
    <div className="productpage-container">
      <div
        style={{
          display: "flex",
          justifyContent: "center",
          gap: 12,
          marginBottom: 25,
          flexWrap: "wrap",
        }}
      >
        <Search
          placeholder="Search products..."
          allowClear
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          onSearch={() => {
            setCurrentPage(1);
            setHasSearched(true);
          }}
          style={{ width: 250 }}
        />

        <Select
          placeholder="Filter by Category"
          allowClear
          style={{ width: 200 }}
          value={selectedCategory}
          onChange={(value) => {
            setSelectedCategory(value);
            setCurrentPage(1);
            setHasSearched(true);
          }}
        >
          {(categories || []).map((c) =>
            c ? (
              <Option key={c.categoryId} value={c.categoryId}>
                {c.categoryName}
              </Option>
            ) : null
          )}
        </Select>

        <Select
          placeholder="Filter by Supplier"
          allowClear
          style={{ width: 200 }}
          value={selectedSupplier}
          onChange={(value) => {
            setSelectedSupplier(value);
            setCurrentPage(1);
            setHasSearched(true);
          }}
        >
          {(suppliers || []).map((s) =>
            s ? (
              <Option key={s.userId} value={s.userId}>
                {s.firstName + " " + s.lastName}
              </Option>
            ) : null
          )}
        </Select>

        <Button onClick={handleClearAll}>Clear All</Button>
      </div>

      {loading ? (
        <div style={{ textAlign: "center", marginTop: 50 }}>
          <Spin size="large" />
        </div>
      ) : hasSearched && products.length > 0 ? (
        <Row gutter={[20, 20]} justify="center">
          {products.map((p) => (
            <Col xs={24} sm={12} md={8} lg={6} key={p.productId}>
              <ProductCard product={p} categoryId ={p.categoryId}/>
            </Col>
          ))}
        </Row>

      ) : (
        <Row gutter={[20, 20]} justify="center">
          {(categories || []).map((cat) => (
            <Col xs={24} sm={12} md={8} lg={6} key={cat.categoryId}>
              <Card
                hoverable
                cover={
                  <img
                    alt={cat.categoryName || "No Name"}
                    src={cat.imgUrl || "/placeholder.png"}
                  />
                }
                onClick={() => handleCategoryClick(cat)}
              >
                <Card.Meta
                  title={cat.categoryName || "No Name"}
                  description={cat.categoryDescription || ""}
                />
              </Card>
            </Col>
          ))}
        </Row>
      )}

      <div className="pagination-container" style={{ textAlign: "center", marginTop: 20 }}>
        <Pagination
          current={currentPage}
          pageSize={PAGE_SIZE}
          total={totalItems}
          onChange={handlePageChange}
          showSizeChanger={false}
        />
      </div>
    </div>
  );
}
