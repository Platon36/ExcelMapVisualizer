import React, { useState, useEffect } from 'react';
import { Link } from 'react-router';
import MapsAPI from '../shared/services/MapsService';
import './MapsPage.css';
import { CreateMapForm } from '../components/CreateMapForm';

export default function MapsPage(props) {
    const [maps, setMaps] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [showCreateForm, setShowCreateForm] = useState(false);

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

    const handleMapCreated = (newMap) => {
        setMaps([...maps, newMap]);
        setShowCreateForm(false);
    };


    return (

        <div className="maps-container">
            <div className="maps-header">
                <h2>Список карт</h2>
                <button
                    className="create-map-btn"
                    onClick={() => setShowCreateForm(true)}
                >
                    + Новая карта
                </button>
            </div>

            {showCreateForm && (
                <CreateMapForm
                    onClose={() => setShowCreateForm(false)}
                    onCreate={handleMapCreated}
                />
            )}

            <div className="maps-grid">
                {maps.map(map => (
                    <Link
                        to={`/app/maps/${map.mapId}`}
                        key={map.mapId}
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
