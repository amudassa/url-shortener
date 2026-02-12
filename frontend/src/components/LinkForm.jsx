import { useState } from 'react';
import { TextField, Button, Alert, Stack, Paper, Typography } from '@mui/material';
import { api } from '../api/client';

export default function LinkForm({ onSuccess }) {
  const [targetUrl, setTargetUrl] = useState('');
  const [slug, setSlug] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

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

    setLoading(true);
    try {
      const body = { targetUrl };
      if (slug.trim()) body.slug = slug.trim();
      await api.createLink(body);
      onSuccess();
    } catch (err) {
      setError(err.message || 'Failed to create link');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Paper sx={{ p: 3, maxWidth: 500 }}>
      <form onSubmit={handleSubmit}>
        <Stack spacing={2}>
          <TextField
            label="Destination URL"
            value={targetUrl}
            onChange={(e) => setTargetUrl(e.target.value)}
            placeholder="https://example.com/my-long-url"
            required
            fullWidth
          />
          <div>
            <TextField
              label="Custom slug (optional)"
              value={slug}
              onChange={(e) => setSlug(e.target.value)}
              placeholder="my-custom-slug"
              fullWidth
            />
            <Typography variant="caption" color="text.secondary">
              Leave blank to auto-generate. 3-50 chars, alphanumeric or hyphens.
            </Typography>
          </div>
          {error && <Alert severity="error">{error}</Alert>}
          <Button type="submit" variant="contained" disabled={loading}>
            {loading ? 'Creating...' : 'Create Short Link'}
          </Button>
        </Stack>
      </form>
    </Paper>
  );
}
