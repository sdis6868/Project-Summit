import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteAuthPage = () => import("authpage_mfe/App");

export function SignUpPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteAuthPage}
      fallback={<LocalUnavailablePage pageName="Sign Up Page" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}

export function LoginPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteAuthPage}
      fallback={<LocalUnavailablePage pageName="Login Page" />}
      retryDelay={100}
      maxRetries={3}
    />
  );
}
