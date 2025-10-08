import React from "react";
import { Link } from "react-router-dom";

const HeaderText = ({ currentPath, isHomePage, isLoggedIn, user }) => {
  if (isHomePage && !isLoggedIn) {
    return (
      <div className="hero-text">
        <h1>Fresh Groceries, Delivered to Your Door.</h1>
        <p>Shop the finest selection of organic produce and pantry essentials.</p>
        <Link to="/categories" className="cta-button">Start Shopping</Link>
      </div>
    );
  }

  let pageTitle = "";
  switch (currentPath) {
    case "/about":
      pageTitle = "About Us";
      break;
    case "/contact":
      pageTitle = "Contact Us";
      break;
    case "/categories":
      pageTitle = "Products";
      break;
    default:
      if (currentPath.startsWith("/categories")) pageTitle = "Products";
      else pageTitle = currentPath.slice(1).replace(/-/g, " ").replace(/\b\w/g, l => l.toUpperCase());
  }

  return (
    <div className="hero-text subpage-text">
      {isHomePage && isLoggedIn && user ? (
        <>
          <h1>Welcome Back, {user.firstName}</h1>
          
          <p>
            {user && (() => {
              const role = user.role?.toUpperCase();
              return (
                <>
                  {role === "CUSTOMER" && "Discover fresh deals and shop your favorite products today."}
                  {role === "SUPPLIER" && "Manage your products and track your orders seamlessly."}
                  {role === "STEWARD" && "Oversee marketplace operations and keep everything running smoothly."}
                </>
              );
            })()}
          </p>

        </>
      ) : (
        <h1>{pageTitle}</h1>
      )}
    </div>
  );
};

export default HeaderText;
