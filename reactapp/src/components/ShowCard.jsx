import React from 'react';

function ShowCard({ show, onDelete }) {
  const handleDelete = () => {
    onDelete(show.id);
  };

  return (
    <div className="show-card">
      <h3>{show.title}</h3>
      <p>Genre: {show.genre || 'N/A'}</p>
      <p>Release Year: {show.releaseYear || 'N/A'}</p>
      <p>Rating: {show.rating || 'N/A'}</p>
      <p>Duration: {show.duration || 'N/A'} minutes</p>
      <button className="delete-btn" onClick={handleDelete}>Delete</button>
    </div>
  );
}

export default ShowCard;