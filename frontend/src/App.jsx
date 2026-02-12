import { Routes, Route } from 'react-router-dom';
import Layout from './components/Layout';
import Dashboard from './pages/Dashboard';
import CreateLink from './pages/CreateLink';
import LinkDetail from './pages/LinkDetail';
import EditLink from './pages/EditLink';

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Layout />}>
        <Route index element={<Dashboard />} />
        <Route path="create" element={<CreateLink />} />
        <Route path="links/:id" element={<LinkDetail />} />
        <Route path="links/:id/edit" element={<EditLink />} />
      </Route>
    </Routes>
  );
}
