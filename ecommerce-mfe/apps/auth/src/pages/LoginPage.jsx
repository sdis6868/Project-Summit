import React from "react";
import LoginForm from "../components/Login/LoginForm";
import "./css/Auth.css";

const LoginPage = () => {
  return (
    <div className="signup-container">
      <div className="left-pane">
        <div className="overlay-content">
          <h1>Welcome Back</h1>
          <p>Login to continue your experience.</p>
        </div>
      </div>

      <div className="right-pane">
        <div className="form-box">
          <LoginForm />
        </div>
      </div>
    </div>
  );
};

export default LoginPage;
