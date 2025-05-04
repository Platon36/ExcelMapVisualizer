import React, { useState, useEffect } from 'react';
import { Link } from 'react-router';
import MapsAPI from '../shared/services/MapsService';
import './MapsPage.css';
import { CreateMapForm } from '../components/CreateMapForm';
import { DeleteButton } from '../components/DeleteButton';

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

    const handleMapDelete = async (mapId, e) => {
        e.stopPropagation();
        try {
            await MapsAPI.deleteMap(mapId);
            setMaps(maps.filter(map => map.mapId !== mapId));
        } catch (err) {
            console.error('Ошибка удаления:', err.response?.data || err.message);
            setError('Не удалось удалить карту: ' + (err.response?.data?.message || err.message));
        }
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
                    <div className="map-item" key={map.mapId}>
                        <Link
                            to={`/app/maps/${map.mapId}`}
                            className="map-link"
                        >
                            <div className="map-content">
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
                                {/* ... даты ... */}
                            </div>
                        </Link>
                        <DeleteButton
                            onClick={(e) => handleMapDelete(map.mapId, e)}
                            className="delete-map-btn"
                        />
                    </div>
                ))}
            </div>
        </div>
    );
}
