import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { toast } from "react-toastify";
import { FaGoogle } from "react-icons/fa";
import { useUser } from "main/UserContext";
import { generateUserUUID, createUser } from "../../helpers/signUpHelpers";
import { GOOGLE_SIGNUP_MESSAGE, SIGNUP_SUCCESS_REDIRECT } from "../../constants/signUpConstants";

const SignUpForm = () => {
  const { dispatch, ACTIONS } = useUser();
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    email: "",
    password: "",
    phone: "",
    role: "",
    companyName: "",
    description: "",
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!formData.role) {
      toast.error("Please select a role.", { position: "top-center" });
      return;
    }

    try {
      const userUUID = generateUserUUID(formData.email, formData.password);
      const data = await createUser(formData, userUUID);

      if (data) {
        toast.success("User registered successfully!", { position: "top-center", autoClose: 2000 });
        setTimeout(() => navigate(SIGNUP_SUCCESS_REDIRECT), 2000);
      } else {
        toast.error("Registration failed.", { position: "top-center" });
      }
    } catch (err) {
      console.error("Error:", err);
      toast.error("Something went wrong while creating user.", { position: "top-center" });
    }
  };

  const handleGoogleAuth = () => toast.info(GOOGLE_SIGNUP_MESSAGE, { position: "top-center" });

  return (
    <form onSubmit={handleSubmit}>
      <div className="form-row">
        <div className="form-group">
          <label>First Name*</label>
          <input type="text" name="firstName" value={formData.firstName} onChange={handleChange} placeholder="First Name" required />
        </div>
        <div className="form-group">
          <label>Last Name*</label>
          <input type="text" name="lastName" value={formData.lastName} onChange={handleChange} placeholder="Last Name" required />
        </div>
      </div>

      <div className="form-row">
        <div className="form-group">
          <label>Email*</label>
          <input type="email" name="email" value={formData.email} onChange={handleChange} placeholder="Email" required />
        </div>
        <div className="form-group">
          <label>Password*</label>
          <input type="password" name="password" value={formData.password} onChange={handleChange} placeholder="Password" required />
        </div>
      </div>

      <div className="form-row">
        <div className="form-group">
          <label>Phone*</label>
          <input type="text" name="phone" value={formData.phone} onChange={handleChange} placeholder="Phone Number" required />
        </div>
        <div className="form-group">
          <label>Role*</label>
          <select name="role" value={formData.role} onChange={handleChange} required>
            <option value="" disabled>Select Role</option>
            <option value="customer">Customer</option>
            <option value="supplier">Supplier</option>
            <option value="steward">Steward</option>
          </select>
        </div>
      </div>

      {formData.role === "supplier" && (
        <>
          <div className="form-group">
            <label>Company Name*</label>
            <input type="text" name="companyName" value={formData.companyName} onChange={handleChange} placeholder="Company Name" required />
          </div>
          <div className="form-group">
            <label>Company Description</label>
            <textarea name="description" value={formData.description} onChange={handleChange} placeholder="Description" rows="3" />
          </div>
        </>
      )}

      <div className="button-row-vertical">
        <button type="submit" className="signup-btn">Sign Up</button>
        <div className="button-row">
          <button type="button" className="google-btn" onClick={handleGoogleAuth}>
            <FaGoogle className="google-icon" /> Google Sign Up
          </button>
          <button type="button" className="alt-btn" onClick={() => navigate("/login")}>
            Already have an account?
          </button>
        </div>
      </div>
    </form>
  );
};

export default SignUpForm;
