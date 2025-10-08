import React from "react";
import { useNavigate } from "react-router-dom";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteProductPage = () => import("productpage_mfe/App");

export function CategoriesContainer() {
  const navigate = useNavigate();
  return (
    <RemoteWrapper
      loadRemote={loadRemoteProductPage}
      fallback={<LocalUnavailablePage pageName="Categories" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}

export function ProductsContainer() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteProductPage}
      fallback={<LocalUnavailablePage pageName="Products" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}

export function ProductDetailsPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteProductPage}
      fallback={<LocalUnavailablePage pageName="Products" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}

