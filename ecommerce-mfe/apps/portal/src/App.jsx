import React, { useEffect } from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import StewardPortal from "./pages/StewardPortal";
import SupplierPortal from "./pages/SupplierPortal";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
// import { useUser } from "main/UserContext";

const App = () => {

  return (
    <BrowserRouter>
      <Routes>
        <Route path="/supplier-portal" element={<SupplierPortal />} />
        <Route path="/steward-portal" element={<StewardPortal />} />
      </Routes>
      <ToastContainer position="top-right" autoClose={2000} />
    </BrowserRouter>
  );
};

export default App;
