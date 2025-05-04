import React from 'react';
import { useDispatch } from 'react-redux';
import { fetchMarkers } from './markerListSlice';

export const FiltersPanel = ({ 
  mapId,
  selectedType,
  setSelectedType,
  priceRange,
  setPriceRange 
}) => {
  const dispatch = useDispatch();

  const handleApplyFilters = () => {
    if (selectedType.length > 50) {
      alert('Type cannot exceed 50 characters');
      return;
    }
    
    dispatch(fetchMarkers({
      mapId,
      type: selectedType.trim(),
      min: priceRange.min,
      max: priceRange.max
    }));
  };

  const handleClearFilters = () => {
    setSelectedType('');
    setPriceRange({ min: '', max: '' });
    dispatch(fetchMarkers(mapId));
  };

  return (
    <div className="filters-container">
      <input
        type="text"
        className="form-control form-control-sm"
        placeholder="Type (e.g. cafe, museum)"
        value={selectedType}
        onChange={(e) => setSelectedType(e.target.value)}
      />

      <input
        type="number"
        className="form-control form-control-sm"
        placeholder="Min price"
        value={priceRange.min}
        onChange={(e) => setPriceRange({...priceRange, min: e.target.value})}
      />

      <input
        type="number"
        className="form-control form-control-sm"
        placeholder="Max price"
        value={priceRange.max}
        onChange={(e) => setPriceRange({...priceRange, max: e.target.value})}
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