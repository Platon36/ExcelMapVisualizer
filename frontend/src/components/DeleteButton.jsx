import React from 'react';

export function DeleteButton({ onClick, className }) {
    return (
        <button
            onClick={onClick}
            className={`delete-button ${className}`}
            aria-label="Удалить карту"
        >
            ×
        </button>
    );
}
