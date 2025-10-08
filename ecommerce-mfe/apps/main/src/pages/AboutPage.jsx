import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteAboutPage = () => import("aboutpage_mfe/AboutPage");

export default function AuthPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteAboutPage}
      fallback={<LocalUnavailablePage pageName="AboutPage" />}  
      retryDelay={100}        
      maxRetries={3}    
    />
  );
}
