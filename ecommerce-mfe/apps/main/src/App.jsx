import React from "react";
import { BrowserRouter, Routes, Route, useLocation } from "react-router-dom";
import Header from "./components/Header/Header";
import Footer from "./components/Footer";
import HomePage from "./pages/HomePage";
import { ProductDetailsPage, ProductsContainer, CategoriesContainer } from "./pages/ProductPage";
import ContactPage from "./pages/ContactPage";
import AboutPage from "./pages/AboutPage";
import { LoginPage, SignUpPage } from "./pages/Auth";
import { StewardPage, SupplierPage } from "./pages/Portal";
import  CartPage  from "./pages/CartPage"
import ProfilePage from "./pages/ProfilePage"
import "./App.css";

import { ToastContainer } from "react-toastify";   
import "react-toastify/dist/ReactToastify.css";   

const Layout = ({ children }) => {
  const location = useLocation();
  const noLayoutRoutes = ["/signup", "/login"];
  const hideLayout = noLayoutRoutes.includes(location.pathname);

  return (
    <div className="app-container">
      {!hideLayout && <Header />}
      <main className="main-content">{children}</main>
      {!hideLayout && <Footer />}
    </div>
  );
};

const AppRoutes = () => {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/categories" element={<CategoriesContainer />} />
      <Route path="/categories/:id" element={<ProductsContainer />} />
      <Route path="/categories/:id/:productId" element={<ProductDetailsPage />} /> 
      <Route path="/about" element={<AboutPage />} />
      <Route path="/contact" element={<ContactPage />} />
      <Route path="/signup" element={<SignUpPage />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/profile" element={<ProfilePage />} />
      <Route path="/cart" element={<CartPage />} />
      <Route path="/supplier-portal" element={<SupplierPage />} />
      <Route path="/steward-portal" element={<StewardPage />} />
    </Routes>
  );
};

const App = () => {
  return (
    <BrowserRouter>
      <Layout>
        <AppRoutes />
        <ToastContainer position="top-right" autoClose={2000} />
      </Layout>
    </BrowserRouter>
  );
};

export default App;
