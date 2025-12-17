import axios from "axios";
import { useEffect, useState } from "react"
import { useParams } from "react-router-dom"

export default function Update(){

    const [mobile,setMobile]=useState({brand:"",price:0,size:0,color:""})
    const {putId}=useParams();

    function getMobile(){
        axios.get(`http://localhost:8787/mob/api/getValue/${putId}`)
        .then((res=>setMobile(res.data)))
        .catch(err=>console.error(err));
    
    }
    useEffect(getMobile,[putId])

    function updateMobile(){
        axios.put(`http://localhost:8787/mob/api/putObj/${putId}`,mobile)
        .then(res=>setMobile(res.data))
        .catch(err=>console.error(err));

        alert("UPDATED SUCCESSFULLY")
    }

    return (
        <div>
            <h1 style={{color:"violet"}}>WELCOME TO UPDATE PAGE....!</h1>
            <label>BRAND : </label>
            <input type="text" value={mobile.brand} onChange={(e)=>setMobile({...mobile,brand:e.target.value})} />

             <label>PRICE : </label>
            <input type="number" value={mobile.price} onChange={(e)=>setMobile({...mobile,price:e.target.value})}/>

             <label>size : </label>
            <input type="number" value={mobile.size} onChange={(e)=>setMobile({...mobile,size:e.target.value})}/>

             <label>COLOR : </label>
            <input type="text" value={mobile.color} onChange={(e)=>setMobile({...mobile,color:e.target.value})}/>

            <button onClick={updateMobile}>update</button>
        </div>
    )
}