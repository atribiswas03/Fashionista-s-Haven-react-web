import React from 'react';
import { Navigate} from 'react-router-dom';
import AdminFeedbackDatabase from '../AdminFeedbackDatabase';

const PrivateRouteFeedbackDatabase = () => {
  const isAuthenticated2 = sessionStorage.getItem('admin') === 'true';
  return isAuthenticated2 ? <AdminFeedbackDatabase/>  : <Navigate to="/login" />;
};

export default PrivateRouteFeedbackDatabase;


