import React from 'react';
import { createRoot } from 'react-dom/client';
import ProfilePage from './pages/ProfilePage';

const root = createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <ProfilePage />
  </React.StrictMode>
);