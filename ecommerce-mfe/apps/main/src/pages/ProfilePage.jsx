import React from "react";
import RemoteWrapper from "../components/RemoteWrapper";
import LocalUnavailablePage from "../components/LocalUnavailablePage";

const loadRemoteProfilePage = () => import("profilepage_mfe/App");

export default function ProfilePage() {
  return (
    <RemoteWrapper
      loadRemote={loadRemoteProfilePage}
      fallback={<LocalUnavailablePage pageName="ProfilePage" />}  
      retryDelay={100}        
      maxRetries={3}    
    />
  );
}