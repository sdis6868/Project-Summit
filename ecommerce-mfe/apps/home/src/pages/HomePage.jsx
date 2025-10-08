import React from "react";
import "./css/Home.css"; 
import HeroSection from "../components/HeroSection";
import IMAGES from "../assets/images";

const HomePage = () => {
  return (
    <div className="homepage-container">
      <HeroSection
        title="Fresh from the Roots"
        text="Fresh food and fresh ideas are at the heart of our food and service.
        We deliver exceptional produce, custom cuts of meat, high-quality
        seafood, and imported foods offering global flavors..."
        buttonText="Explore Our Selection"
        backgroundImage={IMAGES.freshRoots}
        align="left"
      />

      <HeroSection
        title="Sustaining Our Future"
        text="We have a passion for helping others. We proudly partner with more
        local ranchers, growers, and producers than any distributor in the
        industry. We support farm-to-table initiatives to deliver the best
        products from anywhere, to everywhere..."
        buttonText="Learn More"
        backgroundImage={IMAGES.sustainingFuture}
        align="right"
      />
    </div>
  );
};

export default HomePage;
