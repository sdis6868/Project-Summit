import React from "react";
import { useNavigate } from "react-router-dom";
import "./css/LocalUnavailablePage.css";

export default function LocalUnavailablePage({
  pageName = "Page",
  message = "is temporarily unavailable. Please try again in a few moments.",
  icon = "⚠️",
  onRetry,
}) {
  const navigate = useNavigate();

  const handleRetry = () => {
    if (onRetry) {
      onRetry();
    } else {
      window.location.reload(); 
    }
  };

  const handleGoHome = () => {
    navigate("/");
  };

  return (
    <div className="error-container">
      <div className="error-icon">{icon}</div>
      <div className="error-message">
        Oops! The <strong>{pageName}</strong> {message}
      </div>
      <div className="error-actions">
        <button className="error-btn retry" onClick={handleRetry}>
          Retry
        </button>
      </div>
    </div>
  );
}
