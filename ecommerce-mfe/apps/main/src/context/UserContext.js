import React, { createContext, useReducer, useContext, useEffect } from "react";


export const ACTIONS = {
  LOGIN: "LOGIN",
  LOGOUT: "LOGOUT",
  UPDATE_USER: "UPDATE_USER",
  ADD_TO_CART: "ADD_TO_CART",
  REMOVE_FROM_CART: "REMOVE_FROM_CART",
};

const parseJSON = (value) => {
  try {
    return value ? JSON.parse(value) : null;
  } catch (e) {
    console.warn("Failed to parse JSON from localStorage:", value);
    return null;
  }
};


const storedUser = parseJSON(localStorage.getItem("user"));
const storedCart = parseJSON(localStorage.getItem("cart"));

const initialState = {
  isLoggedIn: !!storedUser,
  user: storedUser,
  cart: storedCart || [],
};


const reducer = (state, action) => {
  switch (action.type) {
    case ACTIONS.LOGIN:
      localStorage.setItem("user", JSON.stringify(action.payload));
      return { ...state, isLoggedIn: true, user: action.payload };

    case ACTIONS.LOGOUT:
      localStorage.removeItem("user");
      localStorage.removeItem("cart");
      return { ...state, isLoggedIn: false, user: null, cart: [] };

    case ACTIONS.UPDATE_USER:
      const newState = { ...state };

      if (action.payload.cart) {
        newState.cart = action.payload.cart;
        localStorage.setItem("cart", JSON.stringify(action.payload.cart));
      }

      newState.user = { ...state.user, ...action.payload };
      localStorage.setItem("user", JSON.stringify(newState.user));

      return newState;

    case ACTIONS.ADD_TO_CART:
      if (state.user?.role !== "customer") return state;
      const newCartAdd = [...state.cart, action.payload];
      localStorage.setItem("cart", JSON.stringify(newCartAdd));
      return { ...state, cart: newCartAdd };

    case ACTIONS.REMOVE_FROM_CART:
      if (state.user?.role !== "customer") return state;
      const newCartRemove = state.cart.filter(p => p.id !== action.payload.id);
      localStorage.setItem("cart", JSON.stringify(newCartRemove));
      return { ...state, cart: newCartRemove };

    default:
      return state;
  }
};


const UserContext = createContext();


export const UserProvider = ({ children, mockState }) => {
  const [state, dispatch] = useReducer(reducer, mockState || initialState);

  useEffect(() => {
    if (state.user?.role === "customer") {
      localStorage.setItem("cart", JSON.stringify(state.cart));
    }
  }, [state.cart, state.user]);

  return (
    <UserContext.Provider value={{ state, dispatch, ACTIONS }}>
      {children}
    </UserContext.Provider>
  );
};


export const useUser = () => useContext(UserContext);
