import React from "react";

const HeroSection = ({ title, text, buttonText, backgroundImage, align = "left" }) => {
  const buttonClass = align === "left" ? "homepage-primary-btn" : "homepage-secondary-btn";

  return (
    <section
      className={`homepage-hero-section homepage-${align}-align`}
      style={{ backgroundImage: `url(${backgroundImage})` }}
    >
      <div className="homepage-content-box">
        <h1 className="homepage-section-title">{title}</h1>
        <p className="homepage-section-text">{text}</p>
        <button className={buttonClass}>{buttonText}</button>
      </div>
    </section>
  );
};

export default HeroSection;
