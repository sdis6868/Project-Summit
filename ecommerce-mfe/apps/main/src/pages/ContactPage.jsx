import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteContactPage = () => import("contactpage_mfe/ContactPage");

export default function AuthPage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteContactPage}
      fallback={<LocalUnavailablePage pageName="ContactPage" />}  
      retryDelay={100}        
      maxRetries={3}    
    />
  );
}
