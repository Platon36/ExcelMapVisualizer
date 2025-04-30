import { configureStore } from '@reduxjs/toolkit';


const configureAppStore = () => {
  const store = configureStore({
    reducer: {
    },
  });

  return store;
};

export default configureAppStore;
