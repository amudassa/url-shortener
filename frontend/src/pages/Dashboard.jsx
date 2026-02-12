import { useState, useEffect } from 'react';
import { Typography, Alert, CircularProgress, Box } from '@mui/material';
import { api } from '../api/client';
import LinksTable from '../components/LinksTable';

export default function Dashboard() {
  const [links, setLinks] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    api.getLinks()
      .then(setLinks)
      .catch((err) => setError(err.message || 'Failed to load links'))
      .finally(() => setLoading(false));
  }, []);

  const handleDelete = async (id) => {
    if (!confirm('Delete this link? This cannot be undone.')) return;
    try {
      await api.deleteLink(id);
      setLinks((prev) => prev.filter((l) => l.id !== id));
    } catch (err) {
      setError(err.message || 'Failed to delete link');
    }
  };

  if (loading) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}><CircularProgress /></Box>;
  }

  return (
    <>
      <Typography variant="h5" gutterBottom>All Links</Typography>
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      <LinksTable links={links} onDelete={handleDelete} />
    </>
  );
}
