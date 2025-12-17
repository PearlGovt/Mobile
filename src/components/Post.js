import axios from "axios"
import { useState } from "react"

export default function Post(){

    const [mobile,setMobile] = useState({brand:"",price:"",size:"",color:""})

    function postData() {
        axios.post('http://localhost:8787/mob/api/postValue',mobile)
        .then(res=>console.log(res))
        .catch((err)=>console.error(err))

        alert("Posted succesfully")
    }

    return(
        <div>
            <h1 style={{color:"red"}}>WELCOME TO POST PAGE.....!</h1>

            <label>BRAND :</label>
            <input type="text" value={mobile.brand} onChange={(e)=>setMobile({...mobile,brand:e.target.value})}placeholder="setBrand" />

            <label>PRICE :</label>
            <input type="number" value={mobile.price} onChange={(e)=>setMobile({...mobile,price:e.target.value})} placeholder="setPrice"/>
            
            <label>SIZE :</label>
            <input type="number" value={mobile.size} onChange={(e)=>setMobile({...mobile,size:e.target.value})} placeholder="setSize"/>

            <label>COLOR : </label>
            <input type="text" value={mobile.color} onChange={(e)=>setMobile({...mobile,color:e.target.value})}placeholder="setColor" />
     
            <button onClick={postData} > Save</button>
        </div>
    )
}