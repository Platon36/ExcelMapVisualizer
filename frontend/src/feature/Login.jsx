import {React, useState} from "react"
import {useAuth} from "../shared/AuthProvider"
import {Navigate} from "react-router"
import AuthServiceAPI from "../shared/services/AuthService"

import Button from 'react-bootstrap/Button';
import Form from 'react-bootstrap/Form';

export default function Login() {
  const [isLoading, setLoading] = useState(false);
  const [username, setUserName] = useState("")
  const [password, setPassword] = useState("")

  const {token, setToken} = useAuth()

  const handleUsername = (e) => {
    setUserName(e.target.value)
  }
  const handlePassword = (e) => {
    setPassword(e.target.value)
  }
  const handleSubmit = (event)=> {
    setLoading(true)
    AuthServiceAPI.login(username, password).then(res => {
      setLoading(false)
      setToken(res.data.id_token)
      console.log(res);
    }, err => {
      setLoading(false)
    })
    event.preventDefault();
    return true
  }
  if (token) {
    return <Navigate to="/" />;
  }
  return (
    <Form>
      <Form.Group className="mb-3" controlId="formBasicEmail">
        <Form.Label>Login</Form.Label>
        <Form.Control type="text" placeholder="Enter email" onChange={handleUsername}/>
        <Form.Text className="text-muted" >
          We'll never share your email with anyone else.
        </Form.Text>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formBasicPassword">
        <Form.Label>Password</Form.Label>
        <Form.Control type="password" placeholder="Password" onChange={handlePassword}/>
      </Form.Group>
      <Form.Group className="mb-3" controlId="formBasicCheckbox">
        <Form.Check type="checkbox" label="Check me out" />
      </Form.Group>
      <Button variant="primary" type="submit" onClick={!isLoading?handleSubmit:null}>
        Submit
      </Button>
    </Form>
  );
}
