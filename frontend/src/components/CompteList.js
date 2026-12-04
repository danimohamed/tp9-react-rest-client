import React, { useState, useEffect, useCallback } from 'react';
import axios from 'axios';
import API_BASE_URL from '../config';

function CompteList() {
  const [comptes, setComptes] = useState([]);
  const [soldeTotal, setSoldeTotal] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const loadComptes = useCallback(() => {
    setLoading(true);
    axios.get(`${API_BASE_URL}/comptes`)
      .then(response => {
        setComptes(response.data);
        setError(null);
      })
      .catch(err => setError(err.message))
      .finally(() => setLoading(false));

    axios.get(`${API_BASE_URL}/comptes/solde-total`)
      .then(response => setSoldeTotal(response.data))
      .catch(() => {});
  }, []);

  useEffect(() => {
    loadComptes();
  }, [loadComptes]);

  const deleteCompte = (id) => {
    axios.delete(`${API_BASE_URL}/comptes/${id}`).then(() => loadComptes());
  };

  const addCompte = (event) => {
    event.preventDefault();
    const form = event.target;
    const payload = {
      solde: parseFloat(form.solde.value),
      dateCreation: form.dateCreation.value,
      type: form.type.value,
    };
    axios.post(`${API_BASE_URL}/comptes`, payload).then(() => {
      form.reset();
      loadComptes();
    });
  };

  if (loading) return <div className="alert alert-info">Chargement des comptes...</div>;
  if (error) return <div className="alert alert-danger">Erreur API : {error}</div>;

  return (
    <>
      <div className="card mb-3">
        <div className="card-body d-flex justify-content-between align-items-center">
          <div>
            <div className="text-muted small">Nombre de comptes</div>
            <div className="fs-4 fw-bold">{comptes.length}</div>
          </div>
          <div className="text-end">
            <div className="text-muted small">Solde total</div>
            <div className="fs-4 fw-bold text-success">{soldeTotal.toFixed(2)} DH</div>
          </div>
        </div>
      </div>

      <h2 className="h5">Liste des Comptes</h2>
      <table className="table table-bordered table-hover bg-white">
        <thead className="table-light">
          <tr>
            <th>#</th>
            <th>Solde</th>
            <th>Date de création</th>
            <th>Type</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {comptes.map(compte => (
            <tr key={compte.id}>
              <td>{compte.id}</td>
              <td>{Number(compte.solde).toFixed(2)} DH</td>
              <td>{compte.dateCreation}</td>
              <td>
                <span className={compte.type === 'EPARGNE' ? 'badge bg-success' : 'badge bg-secondary'}>
                  {compte.type}
                </span>
              </td>
              <td>
                <button className="btn btn-sm btn-outline-danger" onClick={() => deleteCompte(compte.id)}>
                  Supprimer
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <h2 className="h5 mt-4">Ajouter un compte</h2>
      <form className="row g-2" onSubmit={addCompte}>
        <div className="col-md-3">
          <input name="solde" type="number" step="0.01" className="form-control" placeholder="Solde" required />
        </div>
        <div className="col-md-3">
          <input name="dateCreation" type="date" className="form-control" required />
        </div>
        <div className="col-md-3">
          <select name="type" className="form-select">
            <option value="COURANT">COURANT</option>
            <option value="EPARGNE">EPARGNE</option>
          </select>
        </div>
        <div className="col-md-3">
          <button type="submit" className="btn btn-primary w-100">Ajouter</button>
        </div>
      </form>
    </>
  );
}

export default CompteList;
