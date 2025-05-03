import React, { Component } from 'react';
import '../assets/App.css';
import { Route, Routes, BrowserRouter, Link } from "react-router";
import { CustomersPage } from '../page/CustomersPage';
import { OneCustomerPage } from '../page/OneCustomerPage';
import { MapMarkerPage } from '../page/MapMarkerPage'
import { LoginPage } from '../page/LoginPage';
import MapLinkPage from '../page/MapLinkPage';
import MapsPage from '../page/MapsPage';
import HomePage from '../page/HomePage';
import { ProtectedRoute } from '../shared/ProtectedRoute';
import Logout from '../feature/Logout';

const  App = () => {
    return (
    <BrowserRouter>
        <div>
          <ul className="nav nav-tabs">
            <li className="nav-item">
              <Link className="nav-link" to="/">Home</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" to="/app/maps">Maps</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" to="/app/maplinks">MapLinks</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" to="/logout">Logout</Link>
            </li>
          </ul>
          <Routes>
            <Route path="/login" element={<LoginPage />} />
            <Route path="/app" element={<ProtectedRoute  />}>
                <Route path="maps/:mapId" element={<MapMarkerPage />} />
                <Route path="maps" element={<MapsPage />} />
                <Route path="customers" element={<CustomersPage />} />
                <Route path="customers/:id" element={<OneCustomerPage />} />
            </Route>
            <Route path="/app/maplinks" element={<MapLinkPage />} />
            <Route path="/logout" element={<Logout />} />
            <Route path="/" exact="true" element={<HomePage />} />
            <Route path="*" element={<div>404... not found </div>} />
          </Routes>
        </div>
    </BrowserRouter>
    );
  }

export default App;
