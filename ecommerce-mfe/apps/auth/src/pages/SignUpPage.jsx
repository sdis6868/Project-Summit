import React from "react";
import SignUpForm from "../components/SignUp/SignUpForm";
import "./css/Auth.css";

const SignUpPage = () => {
  return (
    <div className="signup-container">
      <div className="left-pane">
        <div className="overlay-content">
          <h1>Create Your Account</h1>
          <p>Join us today and start your journey.</p>
        </div>
      </div>

      <div className="right-pane">
        <div className="form-box">
          <SignUpForm />
        </div>
      </div>
    </div>
  );
};

export default SignUpPage;
