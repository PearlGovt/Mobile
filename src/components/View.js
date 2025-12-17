import axios from "axios";
import { useEffect, useState } from "react"
import { useParams } from "react-router-dom"

export default function View() {

    const [mobile, setMobile] = useState({
        brand: '',
        price: 0,
        size: 0,
        color: ""
    })

    const {viewId } = useParams();                 //1

    function getMobile() {
        axios.get(`http://localhost:8787/mob/api/getValue/${viewId}`)
            .then((res) => setMobile(res.data))
            .catch(err => console.error(err));
    }

    useEffect(getMobile, [viewId])              //0.1


    return (
      
        <div>
           
          
            <h1 style={{color:"red"}}>WELCOME TO VIEW PAGE</h1>
            <h1>BRAND : {mobile.brand}</h1>
            <h1>PRICE : {mobile.price}</h1>
            <h1>SIZE : {mobile.size}</h1>
            <h1>COLOR : {mobile.color}</h1>
           
           
        </div>
      
    )
}