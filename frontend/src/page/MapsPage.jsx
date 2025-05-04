import React, { useState, useEffect } from 'react';
import { Link } from "react-router";
import MapsAPI from '../shared/services/MapsService';
import './MapsPage.css';

export default function MapsPage(props) {
    const [maps, setMaps] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        MapsAPI.getAllMaps()
            .then(response => {
                setMaps(response.data);
                setLoading(false);
            })
            .catch(err => {
                setError(err.message);
                setLoading(false);
            });
    }, []);

    if (loading) return <div>Загрузка карт...</div>;
    if (error) return <div>Ошибка: {error}</div>;

    return (
        <div className="maps-container">
            <h2>Мои карты</h2>
            <div className="maps-grid">
                {maps.map(map => (
                    <Link
                        to={`/app/maps/${map.id}`}
                        key={map.id}
                        className="map-card"
                    >
                        <h3>{map.title}</h3>
                      <p>Создано: {new Date(map.createdDate).toLocaleDateString('ru-RU', {
                        year: 'numeric',
                        month: 'long',
                        day: 'numeric'
                      })}</p>
                      <p>Изменено: {new Date(map.modifiedDate).toLocaleDateString('ru-RU', {
                        year: 'numeric',
                        month: 'long',
                        day: 'numeric'
                      })}</p>
                    </Link>
                ))}
            </div>
        </div>
    );
}
