import React from "react";
import { useNavigate } from "react-router-dom";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteProductPage = () => import("cartpage_mfe/App");

export default function CategoriesContainer() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteProductPage}
      fallback={<LocalUnavailablePage pageName="Cart" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}