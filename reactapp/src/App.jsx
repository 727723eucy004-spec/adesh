import React, { useState } from 'react';
import AddShow from './components/AddShow';
import ShowList from './components/ShowList';
import './App.css';

function App() {
  const [refreshKey, setRefreshKey] = useState(0);

  const handleShowAdded = () => {
    setRefreshKey(prev => prev + 1);
  };

  return (
    <div className="app">
      <h1>Netflix Show Management</h1>
      <AddShow onShowAdded={handleShowAdded} />
      <ShowList key={refreshKey} />
    </div>
  );
}

export default App;