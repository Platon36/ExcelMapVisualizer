import { React, useEffect } from 'react'
import { useNavigate } from "react-router";
import { useAuth } from "../shared/AuthProvider";

const Logout = () => {
  const { token, setToken } = useAuth();
  const navigate = useNavigate();
 
  useEffect(()=> {
    setToken()
    navigate("/", { replace: true });
  },[token]);

  return <div>Logout Page</div>;
};

export default Logout;
