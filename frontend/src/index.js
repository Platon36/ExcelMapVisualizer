import ThemeProvider from 'react-bootstrap/ThemeProvider';
import { createRoot } from 'react-dom/client';
import { ErrorBoundary } from "react-error-boundary";

import { Provider } from "react-redux";

import "./assets/index.css";
import configureAppStore from "./app/store";


import AuthProvider from "./shared/AuthProvider";
import App from "./app/App";

const store = configureAppStore();


const root = createRoot(document.getElementById('root'));
root.render(
  <Provider store={store}>
    <AuthProvider>
      <ErrorBoundary fallback="Oops!">
        <ThemeProvider>
          <App />
        </ThemeProvider> 
      </ErrorBoundary>
    </AuthProvider>
  </Provider>
);
