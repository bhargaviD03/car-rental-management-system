import React from 'react'
import './Login.css'
import {useState} from 'react'
import axios from 'axios'
import { Link } from 'react-router-dom'
import { useNavigate } from 'react-router-dom'

export default function Login() {

    const [adminid, setAdminid] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();
    const loginhandle = async (e) => {
        e.preventDefault();

    try{
        const data = {
            adminid: adminid,
            password: password
        };
        console.log("Sending data:", data);
        const response = await axios.post("http://localhost:8080/admin/login",data);
        console.log("Response:", response.data);
       if (response.data === "Login successful") {
        alert("Login successful");
        navigate("/dashboard");
        } else {
        alert("Invalid Admin ID or Password");
        }
    }
    catch(error){
        console.error("Error:", error);
        alert("Login failed. Please try again.");
    }

}
  return (
    <div className='login-container'>
      <form className='login-form' onSubmit={loginhandle}>
        <div className='login-form-group'>
            <label htmlFor='adminid'>Admin Id</label>
            <input type='text' id='adminid' name='adminid' placeholder='Enter your Admin Id'  onChange={(e) => setAdminid(e.target.value)} />
        </div>
        <div className='login-form-group'>
            <label htmlFor='password'>Password</label>
            <input type='password' id='password' name='password' placeholder='Enter your password'  onChange={(e) => setPassword(e.target.value)} />
        </div>
        <button type='submit'>Login</button>
        <p>
        Don't have an account?
        <Link to="/register"> Register here</Link>
        </p>
      </form>
    </div>
  )
}
