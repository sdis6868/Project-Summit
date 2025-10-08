import React, { useEffect, useState } from "react";
import { Table, Button, Modal, Form, Input, InputNumber, Select, Upload, message, Tag } from "antd";
import { UploadOutlined } from "@ant-design/icons";
import { useUser } from "main/UserContext";
import { 
  fetchProductsBySupplierQuery,
  fetchCategoriesQuery,
  createProductMutation,
  deleteProductMutation,
  executeGraphQL
} from "../api/supplier";
import "./css/SupplierPortal.css";

const { Option } = Select;

const SupplierPortal = () => {
  const { state } = useUser();
  const supplierId = state.user?.userId;

  const [products, setProducts] = useState([]);
  const [filteredProducts, setFilteredProducts] = useState([]);
  const [categories, setCategories] = useState([]);
  const [loading, setLoading] = useState(false);
  const [submitting, setSubmitting] = useState(false);
  const [isModalVisible, setIsModalVisible] = useState(false);
  const [statusFilter, setStatusFilter] = useState("ALL");
  const [form] = Form.useForm();

  // Centralized state update
  const updateProductsState = (newProducts) => {
    setProducts(newProducts);
    applyFilter(statusFilter, newProducts);
  };

  const fetchProducts = async () => {
    if (!supplierId) return;
    setLoading(true);
    try {
      const data = await executeGraphQL(fetchProductsBySupplierQuery(supplierId));
      const fetchedProducts = data?.getProductBySupplierId?.data || [];
      updateProductsState(fetchedProducts);
    } catch (err) {
      console.error(err);
      message.error("Error fetching products");
    } finally {
      setLoading(false);
    }
  };

  const fetchCategories = async () => {
    try {
      const data = await executeGraphQL(fetchCategoriesQuery());
      setCategories(data?.getCategories?.data || []);
    } catch (err) {
      console.error(err);
      message.error("Error fetching categories");
    }
  };

  useEffect(() => {
    if (supplierId) {
      fetchProducts();
      fetchCategories();
    }
  }, [supplierId]);

  const applyFilter = (status, productList = products) => {
    if (status === "ALL") setFilteredProducts(productList);
    else setFilteredProducts(productList.filter(p => p.status === status));
  };

  const handleFilterChange = (value) => {
    setStatusFilter(value);
    applyFilter(value);
  };

  const handleAddProduct = async (values) => {
    if (!supplierId) return message.error("Supplier not logged in");

    const imageFile = values.image?.[0]?.originFileObj;
    if (!imageFile) return message.error("Please select an image before submitting");

    setSubmitting(true);

    try {
      const data = await executeGraphQL(createProductMutation({ ...values, supplierId }));
      const product = data?.createProduct?.data;

      if (!product || !(data.createProduct.status >= 200 && data.createProduct.status < 300)) {
        message.error(data.createProduct?.message || "Failed to create product");
        setSubmitting(false);
        return;
      }

      // Upload image
      try {
        const uploadRes = await fetch(product.imgUrl, { method: "PUT", body: imageFile });
        if (!uploadRes.ok) throw new Error("Image upload failed");
        message.success("Product and image uploaded successfully!");
      } catch (err) {
        console.error(err);
        await executeGraphQL(deleteProductMutation(product.productId));
        message.error("Product creation failed due to image upload error. Rolled back.");
        setSubmitting(false);
        return;
      }

      setIsModalVisible(false);
      form.resetFields();
      fetchProducts();
    } catch (err) {
      console.error(err);
      message.error("Error adding product");
    } finally {
      setSubmitting(false);
    }
  };

  const handleDeleteProduct = async (productId) => {
    try {
      const data = await executeGraphQL(deleteProductMutation(productId));
      if (data.deleteProduct?.status >= 200 && data.deleteProduct.status < 300) {
        message.success("Product deleted");
        fetchProducts();
      } else {
        message.error(data.deleteProduct?.message || "Failed to delete product");
      }
    } catch (err) {
      console.error(err);
      message.error("Error deleting product");
    }
  };

  const columns = [
    { title: "Name", dataIndex: "productName", key: "name" },
    { title: "Description", dataIndex: "productDescription", key: "desc" },
    { title: "Price", dataIndex: "price", key: "price" },
    { title: "Discount", dataIndex: "discount", key: "discount" },
    { title: "Stock", dataIndex: "stockQuantity", key: "stock" },
    {
      title: "Status",
      dataIndex: "status",
      key: "status",
      render: (status) => {
        const colorMap = {
          ACTIVE: "green",
          INACTIVE: "orange",
          OUT_OF_STOCK: "red",
          PENDING: "blue",
          ACCEPT: "green",
          REJECT: "red",
        };
        return <Tag color={colorMap[status] || "gray"}>{status}</Tag>;
      },
    },
    {
      title: "Actions",
      key: "actions",
      render: (_, record) => (
        <div style={{ display: "flex", gap: 8 }}>
          <Button type="link" onClick={() => message.info("Update functionality TBD")}>Update</Button>
          <Button type="link" danger onClick={() => handleDeleteProduct(record.productId)}>Delete</Button>
        </div>
      ),
    },
  ];

  return (
    <div style={{ padding: 20 }}>
      <div style={{ display: "flex", justifyContent: "space-between", marginBottom: 16 }}>
        <Button type="primary" onClick={() => setIsModalVisible(true)}>Add Product</Button>
        <Select value={statusFilter} onChange={handleFilterChange} style={{ width: 200 }}>
          <Option value="ALL">All Status</Option>
          <Option value="PENDING">Pending</Option>
          <Option value="ACCEPTED">Accepted</Option>
          <Option value="REJECTED">Rejected</Option>
        </Select>
      </div>

      <Table
        columns={columns}
        dataSource={filteredProducts}
        rowKey="productId"
        loading={loading}
        pagination={{ pageSize: 10 }}
      />

      <Modal
        title="Add Product"
        open={isModalVisible}
        onCancel={() => setIsModalVisible(false)}
        footer={null}
        destroyOnClose
      >
        <Form form={form} layout="vertical" onFinish={handleAddProduct}>
          <Form.Item label="Product Name" name="productName" rules={[{ required: true, max: 150 }]}>
            <Input maxLength={150} />
          </Form.Item>
          <Form.Item label="Product Description" name="productDescription" rules={[{ required: true, max: 1000 }]}>
            <Input.TextArea rows={3} maxLength={1000} />
          </Form.Item>
          <Form.Item label="Price" name="price" rules={[{ required: true }]}>
            <InputNumber min={0} style={{ width: "100%" }} />
          </Form.Item>
          <Form.Item label="Discount (%)" name="discount">
            <InputNumber min={0} max={100} style={{ width: "100%" }} />
          </Form.Item>
          <Form.Item label="Stock Quantity" name="stockQuantity" rules={[{ required: true }]}>
            <InputNumber min={0} style={{ width: "100%" }} />
          </Form.Item>
          <Form.Item label="Category" name="categoryId" rules={[{ required: true }]}>
            <Select placeholder="Select category">
              {categories.map(cat => <Option key={cat.categoryId} value={cat.categoryId}>{cat.categoryName}</Option>)}
            </Select>
          </Form.Item>
          <Form.Item
            label="Upload Image"
            name="image"
            valuePropName="fileList"
            getValueFromEvent={(e) => Array.isArray(e) ? e : e?.fileList}
            rules={[{ required: true, message: "Please select an image!" }]}
          >
            <Upload beforeUpload={() => false} maxCount={1}>
              <Button icon={<UploadOutlined />}>Select Image</Button>
            </Upload>
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" loading={submitting} style={{ width: "100%" }}>
              Add Product
            </Button>
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
};

export default SupplierPortal;
