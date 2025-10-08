import React, { useState, useEffect } from "react";
import {
  Card,
  Avatar,
  Button,
  Descriptions,
  Modal,
  Form,
  Input,
  Upload,
  message,
  Spin,
} from "antd";
import { EditOutlined, UploadOutlined, UserOutlined } from "@ant-design/icons";
import { useUser } from "main/UserContext";
import { updateUserService, fetchUserByIdService } from "../services/userService";
import "./css/ProfilePage.css";

const ProfilePage = () => {
  const { state, dispatch, ACTIONS } = useUser();
  const userId = state?.user?.userId; 
  const [user, setUser] = useState(null);
  const [isModalVisible, setIsModalVisible] = useState(false);
  const [imageFile, setImageFile] = useState(null);
  const [loading, setLoading] = useState(false);
  const [form] = Form.useForm();

  useEffect(() => {
    fetchUser();
  }, [userId]);


  const fetchUser = async () => {
      if (!userId) return;
      setLoading(true);
      try {
        const response = await fetchUserByIdService(userId);
        
        
        if (response?.user) {
          setUser(response.user);
        } else {
          message.error("Failed to load user data");
        }
      } catch (err) {
        console.error(err);
        message.error("Error fetching user data");
      } finally {
        setLoading(false);
      }
    };

  const handleEdit = () => {
    form.setFieldsValue({
      ...user,
      role: user.role?.toUpperCase(),
    });
    setIsModalVisible(true);
  };

  const handleImageChange = (info) => {
  if (info.fileList && info.fileList.length > 0) {
    const latestFile = info.fileList[info.fileList.length - 1];
    if (latestFile.originFileObj) {
      setImageFile(latestFile.originFileObj);
    }
  } else {
    setImageFile(null); 
  }
};

  const handleSubmit = async () => {
    try {
      const values = await form.validateFields();
      setLoading(true);

      const userInput = {
        userId: user.userId,
        firstName: values.firstName,
        lastName: values.lastName,
        email: values.email,
        phone: values.phone,
        address: values.address || "",
        role: user.role,
        attributes: user.attributes || {},
        imgUrl: user.imgUrl,
      };

      const response = await updateUserService(userInput);
      const updatedUser = response?.user;

      if (!updatedUser) throw new Error("Update failed");

      if (imageFile && updatedUser.imgUrl) {
      
        const uploadRes = await fetch(updatedUser.imgUrl, {
          method: "PUT",
          body: imageFile,
        });
        if (!uploadRes.ok) throw new Error("Image upload failed");
        message.success("Image uploaded successfully!");

      }

      setUser(updatedUser);
      dispatch({ type: ACTIONS.LOGIN, payload: updatedUser });
      localStorage.setItem("user", JSON.stringify(updatedUser));

      message.success("Profile updated successfully!");
      fetchUser()
      setIsModalVisible(false);
    } catch (err) {
      console.error(err);
      message.error("Error updating profile.");
    } finally {
      setLoading(false);
    }
  };

  if (!user) return <div className="profilepage-container"><Spin /> Loading user...</div>;

  return (
    <div className="profilepage-container">
      <Card
        className="profile-card"
        cover={
          <div className="profile-cover">
            <Avatar
              size={120}
              src={user.imgUrl || null}
              icon={!user.imgUrl && <UserOutlined />}
              className="profile-avatar"
            />
          </div>
        }
        actions={[
          <Button
            type="primary"
            icon={<EditOutlined />}
            onClick={handleEdit}
          >
            Edit Profile
          </Button>,
        ]}
      >
        <Descriptions
          title={`${user.firstName} ${user.lastName}`}
          column={1}
          bordered
          labelStyle={{ fontWeight: "600" }}
        >
          <Descriptions.Item label="Email">{user.email}</Descriptions.Item>
          <Descriptions.Item label="Phone">{user.phone}</Descriptions.Item>
          <Descriptions.Item label="Address">
            {user.address || "Not provided"}
          </Descriptions.Item>
          <Descriptions.Item label="Role">{user.role?.toUpperCase()}</Descriptions.Item>
          <Descriptions.Item label="Account Created">
            {new Date(user.createdAt).toLocaleDateString() || "-"}
          </Descriptions.Item>
        </Descriptions>
      </Card>

      <Modal
        title="Edit Profile"
        open={isModalVisible}
        onCancel={() => setIsModalVisible(false)}
        onOk={handleSubmit}
        confirmLoading={loading}
        okText="Update"
      >
        <Spin spinning={loading}>
          <Form layout="vertical" form={form}>
            <Form.Item
              name="firstName"
              label="First Name"
              rules={[{ required: true }]}
            >
              <Input />
            </Form.Item>

            <Form.Item
              name="lastName"
              label="Last Name"
              rules={[{ required: true }]}
            >
              <Input />
            </Form.Item>

            <Form.Item
              name="email"
              label="Email"
              rules={[{ required: true, type: "email" }]}
            >
              <Input />
            </Form.Item>

            <Form.Item
              name="phone"
              label="Phone"
              rules={[{ required: true }]}
            >
              <Input />
            </Form.Item>

            <Form.Item name="address" label="Address">
              <Input />
            </Form.Item>

            <Form.Item label="Profile Image">
              <Upload
                beforeUpload={() => false}   
                onChange={handleImageChange} 
                showUploadList={false}     
              >
                <Button icon={<UploadOutlined />}>Select Image</Button>
              </Upload>


              {imageFile && <p className="selected-image">{imageFile.name}</p>}
            </Form.Item>
          </Form>
        </Spin>
      </Modal>
    </div>
  );
};

export default ProfilePage;
