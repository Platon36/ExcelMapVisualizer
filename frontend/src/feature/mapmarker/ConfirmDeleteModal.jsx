import React from 'react';
import './ConfirmDeleteModal.css';

export const ConfirmDeleteModal = ({ show, onHide, onConfirm }) => {
return (
    <div
        className={`modal fade confirm-delete-modal ${show ? 'show' : ''}`} 
        style={{ display: show ? 'block' : 'none' }}
    >
            <div className="modal-dialog">
              <div className="modal-content">
                <div className="modal-header">
                  <h5 className="modal-title">Confirm deletion</h5>
                  <button 
                    type="button" 
                    className="btn-close" 
                    onClick={onHide}
                  ></button>
                </div>
                <div className="modal-body">
                  <p>Delete this marker?</p>
                </div>
                <div className="modal-footer">
                  <button 
                    type="button" 
                    className="btn btn-secondary" 
                    onClick={onHide}
                  >
                    Cancel
                  </button>
                  <button 
                    type="button" 
                    className="btn btn-danger" 
                    onClick={onConfirm}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
    </div>
    );
};