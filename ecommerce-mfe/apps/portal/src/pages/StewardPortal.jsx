import React, { useState, useEffect } from "react";
import { Table, Button, Form, Input, message, Segmented, Card, Typography, Upload, Modal, Popconfirm } from "antd";
import { UploadOutlined } from "@ant-design/icons";
import { useUser } from "main/UserContext";
import { getPendingProducts, getReviewedProducts, updateProductStatus, createSearchProduct } from "../services/productService";
import { addCategory, updateCategory, deleteCategory, getMyCategories } from "../services/categoryService";

const { Title } = Typography;

const StewardPortal = () => {
  const { state } = useUser();
  const stewardId = state.user?.userId;

  const [pendingProducts, setPendingProducts] = useState([]);
  const [reviewedProducts, setReviewedProducts] = useState([]);
  const [myCategories, setMyCategories] = useState([]);
  const [activeView, setActiveView] = useState("Pending Products");

  const [categoryForm] = Form.useForm();
  const [updateForm] = Form.useForm();
  const [submitting, setSubmitting] = useState(false);

  const [updateModalVisible, setUpdateModalVisible] = useState(false);
  const [selectedCategory, setSelectedCategory] = useState(null);

  const [reasonModalVisible, setReasonModalVisible] = useState(false);
  const [currentAction, setCurrentAction] = useState(null); 
  const [currentProduct, setCurrentProduct] = useState(null);
  const [reason, setReason] = useState("");

  const fetchPending = async () => setPendingProducts(await getPendingProducts());
  const fetchReviewed = async () => setReviewedProducts(await getReviewedProducts(stewardId));
  const fetchCategories = async () => setMyCategories(await getMyCategories(stewardId));

  useEffect(() => {
    if (stewardId) {
      fetchPending();
      fetchReviewed();
      fetchCategories();
    }
  }, [stewardId]);

  const pendingColumns = [
    { title: "Name", dataIndex: "productName", key: "productName" },
    { title: "Description", dataIndex: "productDescription", key: "productDescription" },
    { title: "Price", dataIndex: "price", key: "price", render: (text) => `$${text}` },
    {
      title: "Action",
      key: "action",
      render: (_, record) => (
        <>
          <Button
            type="primary"
            onClick={() => {
              setCurrentAction("ACCEPTED");
              setCurrentProduct(record);
              setReasonModalVisible(true);
            }}
            style={{ marginRight: 8 }}
          >
            Accept
          </Button>
          <Button
            danger
            onClick={() => {
              setCurrentAction("REJECTED");
              setCurrentProduct(record);
              setReasonModalVisible(true);
            }}
          >
            Reject
          </Button>
        </>
      ),
    },
  ];

  const reviewedColumns = [
    { title: "Name", dataIndex: "productName", key: "productName" },
    { title: "Description", dataIndex: "productDescription", key: "productDescription" },
    { title: "Price", dataIndex: "price", key: "price", render: (text) => `$${text}` },
    { title: "Status", dataIndex: "status", key: "status" },
  ];

  const myCategoriesColumns = [
    { title: "Name", dataIndex: "categoryName", key: "categoryName" },
    { title: "Description", dataIndex: "categoryDescription", key: "categoryDescription" },
    { title: "Created At", dataIndex: "createdAt", key: "createdAt" },
    {
      title: "Actions",
      key: "actions",
      render: (_, record) => (
        <>
          <Button
            type="link"
            onClick={() => {
              setSelectedCategory(record);
              updateForm.setFieldsValue({
                categoryName: record.categoryName,
                categoryDescription: record.categoryDescription,
              });
              setUpdateModalVisible(true);
            }}
          >
            Update
          </Button>
          <Popconfirm
            title="Are you sure you want to delete this category?"
            onConfirm={() => deleteCategory(record.categoryId, fetchCategories, message)}
            okText="Yes"
            cancelText="No"
          >
            <Button type="link" danger>
              Delete
            </Button>
          </Popconfirm>
        </>
      ),
    },
  ];

  const renderContent = () => {
    switch (activeView) {
      case "Pending Products":
        return <Table rowKey="productId" columns={pendingColumns} dataSource={pendingProducts} pagination={{ pageSize: 10 }} />;
      case "Reviewed Products":
        return <Table rowKey="productId" columns={reviewedColumns} dataSource={reviewedProducts} pagination={{ pageSize: 10 }} />;
      case "Add Category":
        return (
          <Card className="form-card">
            <Title level={3}>Create a New Category</Title>
            <Form form={categoryForm} layout="vertical" onFinish={async (values) => {
              const imageFile = values.image[0]?.originFileObj;
              setSubmitting(true);
              await addCategory(values, stewardId, imageFile, fetchCategories, categoryForm, message);
              setSubmitting(false);
            }}>
              <Form.Item
                name="categoryName"
                label="Category Name"
                rules={[{ required: true, message: "Please enter the category name" }]}
              >
                <Input placeholder="e.g. Electronics" />
              </Form.Item>
              <Form.Item
                name="categoryDescription"
                label="Description"
                rules={[{ required: true, message: "Please enter a description" }]}
              >
                <Input.TextArea rows={4} placeholder="Describe the category" />
              </Form.Item>
              <Form.Item
                label="Upload Image"
                name="image"
                valuePropName="fileList"
                getValueFromEvent={(e) => (Array.isArray(e) ? e : e?.fileList)}
                rules={[{ required: true, message: "Please select an image!" }]}
              >
                <Upload beforeUpload={() => false} maxCount={1}>
                  <Button icon={<UploadOutlined />}>Select Image</Button>
                </Upload>
              </Form.Item>
              <Form.Item>
                <Button type="primary" htmlType="submit" block loading={submitting}>
                  Save Category
                </Button>
              </Form.Item>
            </Form>
          </Card>
        );
      case "My Categories":
        return <Table rowKey="categoryId" columns={myCategoriesColumns} dataSource={myCategories} pagination={{ pageSize: 10 }} />;
      default:
        return null;
    }
  };

  return (
    <div className="steward-portal-container">
      <style>{`
        body { background-color: #f0f2f5; }
        .steward-portal-container { padding: 24px; margin: 1%; background-color: #ffffff; border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .portal-nav { margin-bottom: 24px; }
        .portal-content { margin-top: 24px; }
        .form-card { max-width: 600px; margin: 40px auto; padding: 24px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.09); border: 1px solid #e8e8e8; }
        .form-card .ant-typography { text-align: center; margin-bottom: 24px; }
      `}</style>

      <Segmented
        options={["Pending Products", "Reviewed Products", "Add Category", "My Categories"]}
        value={activeView}
        onChange={setActiveView}
        block
        className="portal-nav"
        size="large"
      />

      <div className="portal-content">{renderContent()}</div>

      <Modal
        title="Update Category"
        open={updateModalVisible}
        onCancel={() => setUpdateModalVisible(false)}
        footer={null}
      >
        <Form form={updateForm} layout="vertical" onFinish={async (values) => {
          await updateCategory(selectedCategory, values, stewardId, fetchCategories, setUpdateModalVisible, message);
        }}>
          <Form.Item
            name="categoryName"
            label="Category Name"
            rules={[{ required: true, message: "Please enter the category name" }]}
          >
            <Input />
          </Form.Item>
          <Form.Item
            name="categoryDescription"
            label="Category Description"
            rules={[{ required: true, message: "Please enter the description" }]}
          >
            <Input.TextArea rows={4} />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" block>
              Update
            </Button>
          </Form.Item>
        </Form>
      </Modal>

      <Modal
        title={`Provide reason for ${currentAction}`}
        open={reasonModalVisible}
        onCancel={() => { setReasonModalVisible(false); setReason(""); }}
        onOk={async () => {
          if (!reason.trim()) { message.error("Please provide a reason."); return; }
          await updateProductStatus(currentProduct.productId, currentAction, stewardId, reason, fetchPending, fetchReviewed, createSearchProduct, message);
          setReasonModalVisible(false);
          setReason("");
        }}
        okText="Submit"
        cancelText="Cancel"
      >
        <Input.TextArea
          rows={4}
          placeholder="Enter reason here..."
          value={reason}
          onChange={(e) => setReason(e.target.value)}
        />
      </Modal>
    </div>
  );
};

export default StewardPortal;
