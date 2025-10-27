import React, { useState } from 'react';
import axios from 'axios';
import { API_ENDPOINTS } from '../config/api';

function AddShow({ onShowAdded }) {
  const [formData, setFormData] = useState({
    title: '',
    genre: '',
    releaseYear: '',
    rating: '',
    duration: ''
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!formData.title || !formData.genre || !formData.releaseYear || !formData.rating || !formData.duration) {
      return;
    }
    
    try {
      await axios.post(API_ENDPOINTS.addShow, formData);
      setFormData({
        title: '',
        genre: '',
        releaseYear: '',
        rating: '',
        duration: ''
      });
      onShowAdded();
    } catch (error) {
      console.error('Error adding show:', error);
    }
  };

  return (
    <div className="add-show">
      <h2>Add New Show</h2>
      <form className="form" onSubmit={handleSubmit}>
        <input
          type="text"
          name="title"
          placeholder="Title"
          value={formData.title}
          onChange={handleChange}
        />
        <input
          type="text"
          name="genre"
          placeholder="Genre"
          value={formData.genre}
          onChange={handleChange}
        />
        <input
          type="number"
          name="releaseYear"
          placeholder="Release Year"
          value={formData.releaseYear}
          onChange={handleChange}
        />
        <input
          type="number"
          name="rating"
          placeholder="Rating"
          value={formData.rating}
          onChange={handleChange}
        />
        <input
          type="number"
          name="duration"
          placeholder="Duration"
          value={formData.duration}
          onChange={handleChange}
        />
        <button type="submit">Add Show</button>
      </form>
    </div>
  );
}

export default AddShow;