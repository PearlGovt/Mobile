import { useEffect, useState } from "react"
import axios from 'axios'
import { useNavigate } from "react-router-dom";

export default function List(){
    
    const [mobiles,setMobiles] = useState([])

    function getDatas() {
        axios.get('http://localhost:8787/mob/api/getValue')
        .then(res=>setMobiles(res.data))
        .catch(err=>console.error(err));
    }
    useEffect(getDatas,[])


     const navigate = useNavigate()

    function naviView(viewId){
        navigate(`/view/${viewId}`)
    }
    function naviUpdate(putId){
        navigate(`/update/${putId}`)
    }

    function DeleteId(id){
        axios.delete(`http://localhost:8787/mob/api/deleteId/${id}`)
        .then(res=>console.log(res))
        .catch(err=>console.error(err));

        alert("Delete SuccessFully");
    }
  

    return(
        <div>
            <h1 style={{color:"green"}}>WELCOME TO LIST PAGE</h1>
            <button onClick={()=>navigate('/post')}>POST PAGE.........!</button>
           <center>
            <table border={5} >
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>BRAND</th>
                        <th>PRICE</th>
                        <th>SIZE</th>
                        <th>COLOR</th>
                        <th>BUTTONS</th>
                    </tr>
                </thead>
                <tbody>
                    {
                        mobiles.map((x)=>(
                            <tr key={x.id} >              {/* key ={x.id} */}
                                <td>{x.id}</td>
                                <td>{x.brand}</td>
                                <td>{x.price}</td>
                                <td>{x.size}</td>
                                <td>{x.color}</td>
                                <td>
                                    <button onClick={()=>naviView(x.id)}>VIEW</button>
                                    <button onClick={()=>naviUpdate(x.id)}>UPDATE</button>
                                    <button onClick={()=>DeleteId(x.id)}>DELETE</button>
                                </td>
                            </tr>
                        ))
                    }
                </tbody>
                </table>
                </center>



        </div>
    )
}