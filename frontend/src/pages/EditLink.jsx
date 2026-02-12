import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import {
  Typography, Paper, TextField, Button, Alert, Stack, CircularProgress, Box
} from '@mui/material';
import { api } from '../api/client';

export default function EditLink() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [targetUrl, setTargetUrl] = useState('');
  const [slug, setSlug] = useState('');
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    api.getLink(parseInt(id, 10))
      .then((link) => {
        setTargetUrl(link.targetUrl);
        setSlug(link.slug);
      })
      .catch((err) => setError(err.message || 'Failed to load link'))
      .finally(() => setLoading(false));
  }, [id]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    if (!targetUrl.trim()) {
      setError('URL is required');
      return;
    }

    try {
      new URL(targetUrl);
    } catch {
      setError('Please enter a valid URL (e.g. https://example.com)');
      return;
    }

    setSaving(true);
    try {
      await api.updateLink(parseInt(id, 10), { targetUrl, slug });
      navigate('/');
    } catch (err) {
      setError(err.message || 'Failed to update link');
    } finally {
      setSaving(false);
    }
  };

  if (loading) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}><CircularProgress /></Box>;
  }

  return (
    <>
      <Typography variant="h5" gutterBottom>Edit Link</Typography>
      <Paper sx={{ p: 3, maxWidth: 500 }}>
        <form onSubmit={handleSubmit}>
          <Stack spacing={2}>
            <TextField
              label="Destination URL"
              value={targetUrl}
              onChange={(e) => setTargetUrl(e.target.value)}
              required
              fullWidth
            />
            <div>
              <TextField
                label="Slug"
                value={slug}
                onChange={(e) => setSlug(e.target.value)}
                fullWidth
              />
              <Typography variant="caption" color="text.secondary">
                enter a valid text 
              </Typography>
            </div>
            {error && <Alert severity="error">{error}</Alert>}
            <Stack direction="row" spacing={1}>
              <Button type="submit" variant="contained" disabled={saving}>
                {saving ? 'Saving...' : 'Save Changes'}
              </Button>
              <Button variant="outlined" onClick={() => navigate('/')}>
                Cancel
              </Button>
            </Stack>
          </Stack>
        </form>
      </Paper>
    </>
  );
}
