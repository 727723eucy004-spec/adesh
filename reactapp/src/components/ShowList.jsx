import React, { useState, useEffect } from 'react';
import axios from 'axios';
import ShowCard from './ShowCard';
import { API_ENDPOINTS } from '../config/api';

function ShowList() {
  const [shows, setShows] = useState([]);

  const fetchShows = async () => {
    try {
      const response = await axios.get(API_ENDPOINTS.getAllShows);
      setShows(response.data);
    } catch (error) {
      console.error('Error fetching shows:', error);
    }
  };

  useEffect(() => {
    fetchShows();
  }, []);

  const handleDelete = async (id) => {
    try {
      await axios.delete(API_ENDPOINTS.deleteShow(id));
      fetchShows();
    } catch (error) {
      console.error('Error deleting show:', error);
    }
  };

  const handleSort = () => {
    const sortedShows = [...shows].sort((a, b) => b.rating - a.rating);
    setShows(sortedShows);
  };

  return (
    <div className="show-list">
      <h2>Show List</h2>
      <button className="sort-btn" onClick={handleSort}>Sort by Rating</button>
      <div className="shows-grid">
        {shows.map(show => (
          <ShowCard key={show.id} show={show} onDelete={handleDelete} />
        ))}
      </div>
    </div>
  );
}

export default ShowList;