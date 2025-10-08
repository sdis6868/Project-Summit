import React from "react";
import { Link } from "react-router-dom";
import { Avatar, Dropdown, Menu, Badge, Modal } from "antd";
import { ShoppingCartOutlined, BellOutlined } from "@ant-design/icons";
import { USER_ROLES } from "./constants";

const HeaderNav = ({ user, isLoggedIn, handleLogout }) => {
  const confirmLogout = () => {
    Modal.confirm({
      title: "Confirm Logout",
      content: "Are you sure you want to log out?",
      okText: "Yes",
      cancelText: "No",
      centered: true,
      onOk: () => handleLogout(),
    });
  };



  const userMenu = (
    <Menu>
      <Menu.Item key="profile">
        <Link to="/profile">Profile</Link>
      </Menu.Item>
      <Menu.Item key="logout" onClick={confirmLogout}>
        Logout
      </Menu.Item>
    </Menu>
  );

  
  const getAvatarColor = (role) => USER_ROLES[role]?.color || "#0b54dbff";

  const renderLinks = () => {
  if (!isLoggedIn) {
    return (
      <>
        <li><Link to="/">Home</Link></li>
        <li><Link to="/categories">Products</Link></li>
        <li><Link to="/about">About</Link></li>
        <li><Link to="/contact">Contact</Link></li>
        <li><Link to="/signup" className="nav-btn signup-btn">Sign-up</Link></li>
      </>
    );
  }

  const roleKey = user?.role?.toUpperCase();
  const roleConfig = USER_ROLES[roleKey];

 
  if (!roleConfig || !roleConfig.navLinks) return null;

  return roleConfig.navLinks.map((link, i) => (
    <li key={i}>
      {link.icon === "cart" ? (
        <Link to={link.path}>
          <Badge count={user.cart?.length || 0} offset={[0, 0]}>
            <ShoppingCartOutlined style={{ fontSize: 18 }} />
          </Badge>
        </Link>
      ) : link.icon === "bell" ? (
        <Link to={link.path}>
          <BellOutlined style={{ fontSize: 18 }} />
        </Link>
      ) : (
        <Link to={link.path}>{link.label}</Link>
      )}
    </li>
  ));
};


  const getAvatarContent = () => {
    // if (user?.imgUrl) {
    //   return <Avatar src={user.imgUrl} size="small" />;
    // }
    const firstLetter = user?.firstName?.[0]?.toUpperCase();
    const roleKey = user?.role?.toUpperCase();
    return (
      <Avatar
        style={{ backgroundColor: getAvatarColor(roleKey) }}
        size="small"
      >
        {firstLetter || "U"}
      </Avatar>
    );
  };

  return (
    <nav className="header-nav">
      <div className="logo">
        <Link to="/">Ecommerce</Link>
      </div>
      <ul className="nav-links">
        {renderLinks()}
        {isLoggedIn && (
          <li>
            <Dropdown overlay={userMenu} placement="bottomRight">
              {getAvatarContent()}
            </Dropdown>
          </li>
        )}
      </ul>
    </nav>
  );
};

export default HeaderNav;
