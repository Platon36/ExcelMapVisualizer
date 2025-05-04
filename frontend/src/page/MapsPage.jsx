import React, { useState, useEffect } from "react";
import MapServiceAPI from "../shared/services/MapsService";
import { Link } from "react-router"; // Импортируем Link для создания ссылок

const MapsPage = () => {
    const [maps, setMaps] = useState([]);
    const [loaded, setLoaded] = useState(false);
    const [error, setError] = useState(false);

    // Загружаем карты при монтировании компонента
    useEffect(() => {
        MapServiceAPI.getAllMaps()
            .then(res => {
                setMaps(res.data);  // Сохраняем данные карт
                setLoaded(true);
                setError(false);
            })
            .catch(err => {
                console.error("Ошибка при загрузке карт:", err);
                setError(true);
            });
    }, []);

    return (
        <div>
            <h1>Список карт</h1>
            {error && <p>Произошла ошибка при загрузке карт.</p>}
            <ul>
                {maps.map(map => (
                    <li key={map.mapId}>
                        <Link to={`${map.mapId}/links`}>
                            {map.title} (ID: {map.mapId})
                        </Link>
                    </li>
                ))}
            </ul>
        </div>
    );
};

export default MapsPage;
