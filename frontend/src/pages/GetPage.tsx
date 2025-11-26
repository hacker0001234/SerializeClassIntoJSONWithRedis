import {useState} from "react";
import type UserDTO from "../interfacies/UserDTO.ts";
import axios from "axios";

export default function GetPage(){
    const [id,setId] = useState<number>();
    const [user,setUser] = useState<UserDTO>({});

    const getUser = () => {
        axios.get(`http://localhost:8080/get/${id}`).then(res => setUser(res.data));
    }

    return(
        <>
            <h1>GetPage</h1>
            <input placeholder={"id"}
                   value={id}
                   onChange={(e) => setId(Number(e.target.value))}
                   type={"number"}/>
            <button onClick={getUser}>get</button>

            <p>id: {user.id}</p>
            <p>name: {user.name}</p>
            <p>email: {user.email}</p>
            <p>createdAt: {user.createdAt}</p>

            <button onClick={()=> window.location.href="/"}>prev</button>
        </>
    )
}