import React from 'react';
import { useDispatch } from 'react-redux';
import { fetchMarkersFiltered } from './markerListSlice';
import {markerIcons} from '../../assets/markerIcons';

export const FiltersPanel = ({ 
  mapId,
  filters,
  setFilters
}) => {
    console.log("mapId:", mapId);
    const dispatch = useDispatch();

    const handleApplyFilters = () => {
      const validationRules = [
          { 
              field: 'minLat', 
              min: -90, 
              max: 90,
              message: 'Latitude must be between -90 and 90'
          },
          {
              field: 'maxLat',
              min: -90,
              max: 90,
              message: 'Latitude must be between -90 and 90'
          },
          {
              field: 'minLng',
              min: -180,
              max: 180,
              message: 'Longitude must be between -180 and 180'
          },
          {
              field: 'maxLng',
              min: -180,
              max: 180,
              message: 'Longitude must be between -180 and 180'
          },
          {
            field: 'min',
            min: 0,
            max: Infinity,
            message: 'Min price cannot be negative'
          },
          {
              field: 'max',
              min: 0,
              max: Infinity,
              message: 'Max price cannot be negative'
          }
      ];

      const errors = validationRules.reduce((acc, { field, min, max, message }) => {
          const value = filters[field];
          if (value !== null && value !== undefined) {
              if (typeof value !== 'number' || value < min || value > max) {
                  acc.push(`${field}: ${message}`);
              }
          }
          return acc;
      }, []);

      if (errors.length > 0) {
          alert(`Validation errors:\n${errors.join('\n')}`);
          return;
      }

      dispatch(fetchMarkersFiltered({
          mapId,
          ...filters
      }));
  };

  const handleClearFilters = () => {
    setFilters({
      type: '',
      min: null,
      max: null,
      iconId: null,
      minLat: null,
      maxLat: null,
      minLng: null,
      maxLng: null,
      attributes: ''
    });
    dispatch(fetchMarkersFiltered(mapId));
  };

  return (
    <div className="filters-container">
      <input
        type="text"
        className="form-control form-control-sm"
        placeholder="Type (e.g. Cafe, Museum)"
        value={filters.type}
        onChange={(e) => setFilters({...filters, type: e.target.value})}
      />

      <select
        className="form-control form-control-sm w-5"
        value={filters.iconId || ''}
        onChange={(e) => setFilters({...filters, iconId: e.target.value || null})}
      >
        {Object.entries(markerIcons).map(([key, icon]) => (
          <option key={key} value={key}>
            {icon}
          </option>
        ))}
      </select>

      <input
          type="number"
          className="form-control form-control-sm"
          placeholder="Min Latitude"
          step="0.000001"
          value={filters.minLat ?? ''}
          onChange={(e) => setFilters({...filters, minLat: e.target.value ? parseFloat(e.target.value) : null})}
      />

      <input
          type="number"
          className="form-control form-control-sm"
          placeholder="Max Latitude"
          step="0.000001"
          value={filters.maxLat ?? ''}
          onChange={(e) => setFilters({...filters, maxLat: e.target.value ? parseFloat(e.target.value) : null})}
      />

      <input
          type="number"
          className="form-control form-control-sm"
          placeholder="Min Longitude"
          step="0.000001"
          value={filters.minLng ?? ''}
          onChange={(e) => setFilters({...filters, minLng: e.target.value ? parseFloat(e.target.value) : null})}
      />

      <input
          type="number"
          className="form-control form-control-sm"
          placeholder="Max Longitude"
          step="0.000001"
          value={filters.maxLng ?? ''}
          onChange={(e) => setFilters({...filters, maxLng: e.target.value ? parseFloat(e.target.value) : null})}
      />

      <input
          type="text"
          className="form-control form-control-sm"
          placeholder="Attributes"
          value={filters.attributes || ''}
          onChange={(e) => setFilters({...filters, attributes: e.target.value})}
      />

      <input
        type="number"
        className="form-control form-control-sm"
        placeholder="Min price"
        value={filters.min ?? ''}
        onChange={(e) => setFilters({...filters, min: e.target.value ? Number(e.target.value) : null})}
      />

      <input
        type="number"
        className="form-control form-control-sm"
        placeholder="Max price"
        value={filters.max ?? ''}
        onChange={(e) => setFilters({...filters, max: e.target.value ? Number(e.target.value) : null})}
      />

      <button 
        className="btn btn-primary btn-sm"
        onClick={handleApplyFilters}
      >
        Apply
      </button>

      <button 
        className="btn btn-secondary btn-sm"
        onClick={handleClearFilters}
      >
        Clear
      </button>
    </div>
  );
};