import React from "react";
import {
  FaCcVisa,
  FaCcMastercard,
  FaCcPaypal,
  FaFacebookF,
  FaTwitter,
  FaInstagram,
  FaLinkedinIn,
} from "react-icons/fa";
import "./css/Footer.css";

const FooterSimple = () => {
  const currentYear = new Date().getFullYear();

  return (
    <footer className="footer-pro">
    
      <div className="footer-middle">
        <div className="footer-payments">
          <FaCcVisa className="payment-icon" title="Visa" />
          <FaCcMastercard className="payment-icon" title="MasterCard" />
          <FaCcPaypal className="payment-icon" title="PayPal" />
        </div>
        <div className="footer-social">
          <a href="#"><FaFacebookF /></a>
          <a href="#"><FaTwitter /></a>
          <a href="#"><FaInstagram /></a>
          <a href="#"><FaLinkedinIn /></a>
        </div>
      </div>
      <div className="footer-bottom">
        <span>© {currentYear} Ecommerce. All rights reserved.</span>
        <div className="footer-legal">
          <a href="#">Privacy Policy</a>
          <a href="#">Terms & Conditions</a>
        </div>
      </div>
    </footer>
  );
};

export default FooterSimple;
