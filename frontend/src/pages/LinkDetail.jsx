import { useState, useEffect } from 'react';
import { useParams, Link as RouterLink } from 'react-router-dom';
import {
  Typography, Paper, Alert, CircularProgress, Box, Button, Chip
} from '@mui/material';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import { api } from '../api/client';
import ClickChart from '../components/ClickChart';
import ClicksTable from '../components/ClicksTable';

export default function LinkDetail() {
  const { id } = useParams();
  const [link, setLink] = useState(null);
  const [analytics, setAnalytics] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    if (!id) return;
    const linkId = parseInt(id, 10);

    Promise.all([api.getLink(linkId), api.getAnalytics(linkId)])
      .then(([linkData, analyticsData]) => {
        setLink(linkData);
        setAnalytics(analyticsData);
      })
      .catch((err) => setError(err.message || 'Failed to load data'))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}><CircularProgress /></Box>;
  }
  if (error) return <Alert severity="error">{error}</Alert>;
  if (!link || !analytics) return <Alert severity="error">Link not found.</Alert>;

  return (
    <>
      <Button
        component={RouterLink}
        to="/"
        startIcon={<ArrowBackIcon />}
        sx={{ mb: 2 }}
      >
        Back to Dashboard
      </Button>

      <Paper sx={{ p: 3, mb: 3 }}>
        <Typography variant="h5" gutterBottom>{link.slug}</Typography>
        <Typography variant="body1" gutterBottom>
          <strong>Short URL:</strong> <code>{link.shortUrl}</code>
        </Typography>
        <Typography variant="body1" gutterBottom>
          <strong>Target:</strong>{' '}
          <a href={link.targetUrl} target="_blank" rel="noopener noreferrer">
            {link.targetUrl}
          </a>
        </Typography>
        <Box sx={{ mt: 1 }}>
          <Chip
            label={`${analytics.totalClicks} total clicks`}
            color="primary"
            size="medium"
          />
        </Box>
      </Paper>

      <Typography variant="h6" gutterBottom>Clicks by Day</Typography>
      <ClickChart data={analytics.clicksByDay} />

      <Typography variant="h6" sx={{ mt: 3 }} gutterBottom>Recent Clicks</Typography>
      <ClicksTable clicks={analytics.recentClicks} />
    </>
  );
}
