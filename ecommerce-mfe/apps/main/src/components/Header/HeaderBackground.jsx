import React from "react";
import Slider from "react-slick";
import { SLIDER_IMAGES, STATIC_IMAGE } from "./constants";
import "slick-carousel/slick/slick.css";
import "slick-carousel/slick/slick-theme.css";

const HeaderBackground = ({ isHomePage, isLoggedIn }) => {
  const sliderSettings = {
    dots: false,
    infinite: true,
    speed: 1000,
    fade: true,
    cssEase: "linear",
    slidesToShow: 1,
    slidesToScroll: 1,
    autoplay: true,
    autoplaySpeed: 5000,
    arrows: false,
  };

  if (isHomePage && !isLoggedIn) {
    return (
      <div className="header-slider-background">
        <Slider {...sliderSettings}>
          {SLIDER_IMAGES.map((img, i) => (
            <div key={i}>
              <img src={img} alt={`Slide ${i + 1}`} className="slider-image-bg" />
            </div>
          ))}
        </Slider>
      </div>
    );
  }

  return (
    <div className="header-static-background">
      <img src={STATIC_IMAGE} alt="Header background" className="slider-image-bg" />
    </div>
  );
};

export default HeaderBackground;
