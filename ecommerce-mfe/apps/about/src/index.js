import React from 'react';
import { createRoot } from 'react-dom/client';
import AboutPage from './pages/AboutPage';

const root = createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <AboutPage />
  </React.StrictMode>
);