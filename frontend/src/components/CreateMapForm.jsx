import React, { useState } from 'react';
import MapsAPI from '../shared/services/MapsService';
import './CreateMapForm.css';

export const CreateMapForm = ({ onClose, onCreate }) => {
    const [newMapTitle, setNewMapTitle] = useState('');
    const [isPublic, setIsPublic] = useState(false);
    const [error, setError] = useState('');
    const [userId] = useState(1);

    const handleSubmit = () => {
        if (!newMapTitle.trim()) {
            setError('Введите название карты');
            return;
        }

        MapsAPI.createMap({
            title: newMapTitle,
            isPublic: isPublic,
            userId: userId
        })
            .then(response => {
                onCreate(response.data);
                onClose();
            })
            .catch(err => {
                setError('Ошибка создания: ' + err.message);
            });
    };

    return (
        <div className="create-map-form">
            <input
                type="text"
                value={newMapTitle}
                onChange={(e) => setNewMapTitle(e.target.value)}
                placeholder="Название карты"
            />
            <label className="visibility-toggle">
                <input
                    type="checkbox"
                    checked={isPublic}
                    onChange={(e) => setIsPublic(e.target.checked)}
                />
                Публичная карта
            </label>
            {error && <div className="error-message">{error}</div>}
            <div className="form-actions">
                <button className="confirm-btn" onClick={handleSubmit}>Создать</button>
                <button className="cancel-btn" onClick={onClose}>Отмена</button>
            </div>
        </div>
    );
};
