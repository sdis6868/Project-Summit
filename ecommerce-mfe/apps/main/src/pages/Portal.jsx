import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteAuthPage = () => import("portalpage_mfe/App");

export function StewardPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteAuthPage}
      fallback={<LocalUnavailablePage pageName="Steward Page" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}

export function SupplierPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteAuthPage}
      fallback={<LocalUnavailablePage pageName="Supplier Page" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}
