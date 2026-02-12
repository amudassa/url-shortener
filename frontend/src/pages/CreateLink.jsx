import { useNavigate } from 'react-router-dom';
import { Typography } from '@mui/material';
import LinkForm from '../components/LinkForm';

export default function CreateLink() {
  const navigate = useNavigate();

  return (
    <>
      <Typography variant="h5" gutterBottom>Create Short Link</Typography>
      <LinkForm onSuccess={() => navigate('/')} />
    </>
  );
}
