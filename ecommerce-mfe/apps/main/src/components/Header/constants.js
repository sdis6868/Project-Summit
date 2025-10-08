import IMAGES from "../../assets/images";

export const SLIDER_IMAGES = [IMAGES.header01, IMAGES.header02, IMAGES.header03];
export const STATIC_IMAGE = IMAGES.header_default;

export const USER_ROLES = {
  CUSTOMER: {
    color: "#097feeff",
    navLinks: [
      { path: "/", label: "Home" },
      { path: "/categories", label: "Products" },
      { path: "/cart", icon: "cart" },
      { path: "/notifications", icon: "bell" },
    ],
  },
  SUPPLIER: {
    color: "#52c41a",
    navLinks: [
      { path: "/", label: "Home" },
      { path: "/supplier-portal", label: "Supplier Portal" },
      { path: "/notifications", icon: "bell" },
    ],
  },
  STEWARD: {
    color: "#fa8c16",
    navLinks: [
      { path: "/", label: "Home" },
      { path: "/steward-portal", label: "Steward Portal" },
      { path: "/notifications", icon: "bell" },
    ],
  },
};
