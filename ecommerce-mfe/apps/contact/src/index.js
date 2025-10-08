import React from 'react';
import { createRoot } from 'react-dom/client';
import ContactPage from './pages/ContactPage';

const root = createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <ContactPage />
  </React.StrictMode>
);