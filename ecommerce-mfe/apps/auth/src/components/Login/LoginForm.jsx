import React, { useState } from "react";
import { toast } from "react-toastify";
import { FaGoogle } from "react-icons/fa";
import { useUser } from "main/UserContext";
import { generateUserUUID, fetchUserByUUID } from "../../helpers/loginHelpers";
import {
  GOOGLE_LOGIN_MESSAGE,
  LOGIN_REDIRECT_URL,
} from "../../constants/loginConstants";

const LoginForm = () => {
  const { dispatch, ACTIONS } = useUser();
  const [formData, setFormData] = useState({ email: "", password: "" });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    const { email, password } = formData;

    if (!email || !password) {
      toast.error("Please fill in email and password.");
      return;
    }

    try {
      const userUUID = generateUserUUID(email, password);
      const data = await fetchUserByUUID(userUUID);

      if (data?.user) {
        const { user } = data;

        const userData = {
          userId: user.userId,
          firstName: user.firstName,
          lastName: user.lastName,
          email: user.email,
          phone: user.phone,
          address: user.address || "",
          attributes: user.attributes || {},
          imgUrl: user.imgUrl || "",
          role: user.role?.toLowerCase() || "customer",
          createdAt: user.createdAt,
          updatedAt: user.updatedAt,
        };

        dispatch({ type: ACTIONS.LOGIN, payload: userData });
        localStorage.setItem("user", JSON.stringify(userData));

        toast.success("Login successful");
        setTimeout(() => (window.location.href = LOGIN_REDIRECT_URL), 1500);
      } else {
        toast.error(`Login failed: ${data?.message || "User does not exist"}`);
      }
    } catch (err) {
      console.error("Login error:", err);
      toast.error("Something went wrong during login.");
    }
  };

  const handleGoogleAuth = () => toast.info(GOOGLE_LOGIN_MESSAGE);

  return (
    <form onSubmit={handleSubmit}>
      <div className="form-row">
        <div className="form-group">
          <label>Email*</label>
          <input
            type="email"
            name="email"
            value={formData.email}
            onChange={handleChange}
            placeholder="Email"
            required
          />
        </div>
        <div className="form-group">
          <label>Password*</label>
          <input
            type="password"
            name="password"
            value={formData.password}
            onChange={handleChange}
            placeholder="Password"
            required
          />
        </div>
      </div>

      <div className="button-row-vertical">
        <button type="submit" className="signup-btn">Log In</button>
        <div className="button-row">
          <button type="button" className="google-btn" onClick={handleGoogleAuth}>
            <FaGoogle className="google-icon" /> Google Login
          </button>
          <button
            type="button"
            className="alt-btn"
            onClick={() => (window.location.href = "/signup")}
          >
            Create an account
          </button>
        </div>
      </div>
    </form>
  );
};

export default LoginForm;
