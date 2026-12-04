import React from 'react';
import CompteList from './components/CompteList';

function App() {
  return (
    <div className="container py-4">
      <div className="d-flex align-items-center justify-content-between mb-2">
        <h1 className="h3 mb-0">TP 9 — Compte Client</h1>
        <span className="badge bg-primary">React + API REST</span>
      </div>
      <p className="text-muted">
        Client React consommant l'API bancaire Spring Boot (JSON) via axios.
      </p>
      <CompteList />
    </div>
  );
}

export default App;
