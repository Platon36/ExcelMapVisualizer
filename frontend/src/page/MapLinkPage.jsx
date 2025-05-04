import React, { useEffect, useState } from "react";
import { useParams } from "react-router";
import MapServiceAPI from "../shared/services/MapsService";
import MapLinkServiceAPI from "../shared/services/MapLinkService";
import styles from './MapLinkPage.module.css';  // Импорт стилей

const MapLinkPage = () => {
    const { mapId } = useParams();
    const [links, setLinks] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [showForm, setShowForm] = useState(false);
    const [newLinkData, setNewLinkData] = useState({
        shortUrl: "",
        isPublic: false
    });
    const [editingLink, setEditingLink] = useState(null);

    useEffect(() => {
        loadLinks();
    }, [mapId]);

    const loadLinks = () => {
        setLoading(true);
        MapServiceAPI.getLinksByMapId(mapId)
            .then(res => {
                setLinks(res.data);
                setLoading(false);
            })
            .catch(err => {
                setError("Ошибка при загрузке ссылок");
                setLoading(false);
            });
    };

    const deleteLink = (id) => {
        MapLinkServiceAPI.delete(id).then(() => loadLinks());
    };

    const togglePublic = (link) => {
        const updatedLink = { ...link, isPublic: !link.isPublic };
        setLinks(prevLinks =>
            prevLinks.map(l => l.id === link.id ? updatedLink : l)
        );

        MapLinkServiceAPI.patch(link.id, updatedLink).catch(() => {
            loadLinks();
        });
    };

    const createLink = () => {
        const newLink = {
            mapId: parseInt(mapId),
            shortUrl: `auto-${Date.now()}`,
            isPublic: false
        };
        MapLinkServiceAPI.create(newLink).then(() => loadLinks());
    };

    const handleFormChange = (e) => {
        const { name, value, type, checked } = e.target;
        setNewLinkData({
            ...newLinkData,
            [name]: type === "checkbox" ? checked : value
        });
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        const { shortUrl, isPublic } = newLinkData;
        if (shortUrl) {
            const newLink = {
                mapId: parseInt(mapId),
                shortUrl,
                isPublic
            };
            MapLinkServiceAPI.create(newLink).then(() => {
                setShowForm(false);
                loadLinks();
            }).catch((err) => {
                setError("Ошибка при создании новой ссылки");
            });
        }
    };

    const handleEditChange = (e) => {
        setEditingLink({
            ...editingLink,
            shortUrl: e.target.value
        });
    };

    const handleEditSubmit = (e) => {
        e.preventDefault();
        if (editingLink && editingLink.id) {
            const { id, shortUrl } = editingLink;
            //const updatedLink = {shortUrl};
            const updatedLink = {id, shortUrl};
            console.log(updatedLink);
            
            MapLinkServiceAPI.patch(id, updatedLink)
                .then((res) => {
                    setEditingLink(null);
                    loadLinks();
                })
                .catch((err) => {
                    setError("Ошибка при обновлении ссылки");
                });
        } else {
            setError("Не удалось найти ссылку для обновления");
        }
    };

    const toggleFormVisibility = () => {
        setShowForm(prevState => !prevState);
    };

    if (loading) return <p>Загрузка ссылок...</p>;
    if (error) return <p style={{ color: "red" }}>{error}</p>;

    return (
        <div className={styles.container}>
            <h1 style={{ color: "white" }}>Ссылки для карты ID: {mapId} </h1>
            <button onClick={createLink} className={styles.button}>Создать новую ссылку</button>
            <button onClick={toggleFormVisibility} className={styles.button}>
                {showForm ? "Отмена" : "Создать новую ссылку вручную"}
            </button>

            {showForm && (
                <form onSubmit={handleSubmit} className={styles.form}>
                    <div>
                        <label style={{ color: "black" }}>Короткий URL:</label>
                        <input
                            type="text"
                            name="shortUrl"
                            value={newLinkData.shortUrl}
                            onChange={handleFormChange}
                            required
                        />
                    </div>
                    <div className={styles.checkboxContainer}>
                        <label style={{ color: "black" }}>Публичная:</label>
                        <input
                            type="checkbox"
                            name="isPublic"
                            checked={newLinkData.isPublic}
                            onChange={handleFormChange}
                        />
                    </div>
                    <button type="submit" className={styles.button}>Создать</button>
                </form>
            )}

            {editingLink && (
                <form onSubmit={handleEditSubmit} className={styles.form}>
                    <div>
                        <label style={{ color: "black" }}>Новое название URL:</label>
                        <input
                            type="text"
                            value={editingLink.shortUrl}
                            onChange={handleEditChange}
                            required
                        />
                    </div>
                    <button type="submit" className={styles.button}>Сохранить</button>
                    <button type="button" onClick={() => setEditingLink(null)} className={styles.button}>Отмена</button>
                </form>
            )}

            <ul>
                {links.map(link => (
                    <li key={link.id}>
                        <p><strong>ID:</strong> {link.id}</p>
                        <p><strong>Карта:</strong> {link.mapId}</p>
                        <p><strong>Короткий URL:</strong> {link.shortUrl}</p>
                        <p><strong>Публична:</strong> {link.isPublic ? "Да" : "Нет"}</p>
                        <p><strong>Создана:</strong> {link.createdAt}</p>
                        <p><strong>Изменена:</strong> {link.modifiedDate}</p>
                        <button onClick={() => deleteLink(link.id)} className={styles.button}>Удалить</button>
                        <button onClick={() => togglePublic(link)} className={styles.button}>
                            Сделать {link.isPublic ? "приватной" : "публичной"}
                        </button>
                        <button onClick={() => setEditingLink(link)} className={styles.button}>
                            Поменять название
                        </button>
                        <hr />
                    </li>
                ))}
            </ul>
        </div>
    );
};

export default MapLinkPage;
