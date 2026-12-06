import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';

import './styles/global.css';

import { App } from './app/App';
import { createServices } from './app/services';

const root = document.getElementById('root');
if (root === null) {
  throw new Error('index.html has no #root element');
}

createRoot(root).render(
  <StrictMode>
    <App services={createServices()} />
  </StrictMode>,
);
