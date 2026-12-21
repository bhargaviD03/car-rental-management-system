import React from 'react'
import './Register.css'
import {useState} from 'react'
import axios from 'axios'
import { Link } from 'react-router-dom'
import { useNavigate } from 'react-router-dom'
export default function Register() {

    const [adminid, setAdminid] = useState('');
    const [role, setRole] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();
   
const registerhandle = async (e) => {
    e.preventDefault();

    try {
        const data = {
            adminid: adminid,
            role: role,
            password: password
        };
        console.log("Sending data:", data);
        const response = await axios.post("http://localhost:8080/admin/register",data);
        console.log("Response:", response.data);
        alert(response.data);
        navigate("/");
    } catch (error) {
        console.error("Registration error:", error);
        alert("Error registering admin. Please try again.");
    }
};

 
  return (
    <div className='register-container'>

        <form className='register-form' onSubmit={registerhandle}>
            <div className='register-form-group'>
                <label htmlFor='adminid'>Admin Id</label>
                <input type='text' id='adminid' name='adminid' placeholder='Enter your Admin Id'  onChange={(e) => setAdminid(e.target.value)} />
            </div>
            <div className='register-form-group'>
                <label htmlFor='role'>Role</label>
                <input type='text' id='role' name='role' placeholder='Enter your role'  onChange={(e) => setRole(e.target.value)} />
            </div>
            <div className='register-form-group'>
                <label htmlFor='password'>Password</label>
                <input type='password' id='password' name='password' placeholder='Enter your password'  onChange={(e) => setPassword(e.target.value)} />
            </div>
            <button type='submit' >Register</button>
            <p>Already have an account?
            <Link to="/"> Login here</Link>
            </p>
        </form>
      
    </div>
  )
}
