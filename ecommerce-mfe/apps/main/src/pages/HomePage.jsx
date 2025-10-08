import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteHomePage = () => import("homepage_mfe/HomePage");

export default function HomePage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteHomePage}
      fallback={<LocalUnavailablePage pageName="HomePage" />}  
      retryDelay={100}        
      maxRetries={3}    
    />
  );
}
