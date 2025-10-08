import React, { useEffect } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { useUser } from "../../context/UserContext";
import HeaderNav from "./HeaderNav";
import HeaderBackground from "./HeaderBackground";
import HeaderText from "./HeaderText";
import "../css/Header.css";

const Header = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const { state, dispatch, ACTIONS } = useUser();
  const currentPath = location.pathname;
  const isHomePage = currentPath === "/";

  useEffect(() => {
    const storedUser = localStorage.getItem("user");
    if (storedUser) {
      dispatch({ type: ACTIONS.LOGIN, payload: JSON.parse(storedUser) });
    }
  }, [dispatch]);

  useEffect(() => {
    const handleStorageChange = () => {
      const storedUser = localStorage.getItem("user");
      if (storedUser) dispatch({ type: ACTIONS.LOGIN, payload: JSON.parse(storedUser) });
      else dispatch({ type: ACTIONS.LOGOUT });
    };
    window.addEventListener("storage", handleStorageChange);
    return () => window.removeEventListener("storage", handleStorageChange);
  }, [dispatch]);

  const handleLogout = () => {
    dispatch({ type: ACTIONS.LOGOUT });
    localStorage.removeItem("user");
    localStorage.removeItem("cart");
    navigate("/");
  };

  return (
    <header className={`professional-header ${isHomePage ? "home-header" : "subpage-header"}`}>
      <HeaderBackground isHomePage={isHomePage} isLoggedIn={state.isLoggedIn} />
      <div className="header-content-overlay">
        <HeaderNav user={state.user} isLoggedIn={state.isLoggedIn} handleLogout={handleLogout} />
        <HeaderText
          currentPath={currentPath}
          isHomePage={isHomePage}
          isLoggedIn={state.isLoggedIn}
          user={state.user}
        />
      </div>
    </header>
  );
};

export default Header;
