import React, { useEffect, useState } from "react";
import { useParams } from "react-router";
import MapServiceAPI from "../shared/services/MapsService";
import MapLinkServiceAPI from "../shared/services/MapLinkService";
import styles from './MapLinkPage.module.css';  // Импорт стилей
import { Link } from "react-router";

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
            const updatedLink = { id, shortUrl };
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
        <div className={styles.mapLinkContainer}>
            <h1 className={styles.mapLinkTitle}>Ссылки для карты ID: {mapId} </h1>
            <button onClick={createLink} className={styles.mapLinkButton}>Создать новую ссылку</button>
            <button onClick={toggleFormVisibility} className={styles.mapLinkButton}>
                {showForm ? "Отмена" : "Создать новую ссылку вручную"}
            </button>

            {showForm && (
                <form onSubmit={handleSubmit} className={styles.mapLinkForm}>
                    <div>
                        <label className={styles.mapLinkFormLabel}>Короткий URL:</label>
                        <input
                            type="text"
                            name="shortUrl"
                            value={newLinkData.shortUrl}
                            onChange={handleFormChange}
                            required
                            className={styles.mapLinkFormInput}
                        />
                    </div>
                    <div className={styles.mapLinkCheckboxContainer}>
                        <label className={styles.mapLinkFormLabel}>Публичная:</label>
                        <input
                            type="checkbox"
                            name="isPublic"
                            checked={newLinkData.isPublic}
                            onChange={handleFormChange}
                            className={styles.mapLinkCheckbox}
                        />
                    </div>
                    <button type="submit" className={styles.mapLinkFormButton}>Создать</button>
                </form>
            )}

            {editingLink && (
                <form onSubmit={handleEditSubmit} className={styles.mapLinkForm}>
                    <div>
                        <label className={styles.mapLinkFormLabel}>Новое название URL:</label>
                        <input
                            type="text"
                            value={editingLink.shortUrl}
                            onChange={handleEditChange}
                            required
                            className={styles.mapLinkFormInput}
                        />
                    </div>
                    <button type="submit" className={styles.mapLinkFormButton}>Сохранить</button>
                    <button type="button" onClick={() => setEditingLink(null)} className={styles.mapLinkButton}>Отмена</button>
                </form>
            )}

            <ul className={styles.mapLinkList}>
                {links.map(link => (
                    <li key={link.id} className={styles.mapLinkItem}>
                        <p><strong>ID:</strong> {link.id}</p>
                        <p><strong>Карта:</strong> {link.mapId}</p>
                        <p><strong>Короткий URL:</strong> {link.shortUrl}</p>
                        <p><strong>Публична:</strong> {link.isPublic ? "Да" : "Нет"}</p>
                        <p><strong>Создана:</strong> {link.createdAt}</p>
                        <p><strong>Изменена:</strong> {link.modifiedDate}</p>

                        <p>
                            <strong>Полная ссылка:</strong>{' '}
                            <Link
                                to={`/app/links/${link.shortUrl}`}
                                state={{ mapId: link.mapId }}
                            >
                                {`${window.location.origin}/app/links/${link.shortUrl}`}
                            </Link>
                        </p>

                        <button onClick={() => deleteLink(link.id)} className={styles.mapLinkButton}>Удалить</button>
                        <button onClick={() => togglePublic(link)} className={styles.mapLinkButton}>
                            Сделать {link.isPublic ? "приватной" : "публичной"}
                        </button>
                        <button onClick={() => setEditingLink(link)} className={styles.mapLinkButton}>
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
