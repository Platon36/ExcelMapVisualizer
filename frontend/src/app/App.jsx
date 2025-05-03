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
import Nav from 'react-bootstrap/Nav';
import { useAuth } from '../shared/AuthProvider';

const  App = () => {
    return <BrowserRouter>
        <div>
          <Nav>
            <Nav.Item>
              <Nav.Link href="/">Home</Nav.Link>
            </Nav.Item>
            <Nav.Item>
              <Nav.Link href="/app/mapmarker">MapMarker</Nav.Link>
            </Nav.Item>
            <Nav.Item>
              <Nav.Link href="/app/maps">Maps</Nav.Link>
            </Nav.Item>
            <Nav.Item>
              <Nav.Link href="/app/maplinks">MapLinks</Nav.Link>
            </Nav.Item>
            <Nav.Item>
              <Nav.Link href="/logout">Logout</Nav.Link>
            </Nav.Item>
          </Nav>
          <Routes>
            <Route path="/login" element={<LoginPage />} />
            <Route path="/app" element={<ProtectedRoute  />}>
                <Route path="/app/mapmarker" element={<MapMarkerPage />} />
                <Route path="/app/maps" element={<MapsPage />} />
                <Route path="/app/maps/:mapId/links" element={<MapLinkPage />} />
                <Route path="/app/customers" element={<CustomersPage />} />
                <Route path="/app/customers/:id" element={<OneCustomerPage />} />
            </Route>
            <Route path="/app/maplinks" element={<MapLinkPage />} />
            <Route path="/logout" element={<Logout />} />
            <Route path="/" exact="true" element={<HomePage />} />
            <Route path="*" element={<div>404... not found </div>} />
          </Routes>
        </div>
    </BrowserRouter>
  }

export default App;
