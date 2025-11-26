import {useState} from "react";
import type UserDTO from "../interfacies/UserDTO.ts";
import axios from "axios";

export default function MainPage() {
    const [data, setData] = useState<UserDTO>({});


    const addUser = () => {
        axios.post("http://localhost:8080/add", data).then(res => console.log(res.data));
    }

    return (
        <>
            <h1>MainPage</h1>
            <input placeholder={"id"}
                   value={data.id ?? ""}
                   onChange={(e) =>
                       setData(prev => ({
                           ...prev,
                           id: e.target.value === "" ? undefined : Number(e.target.value)
                       }))}
                   type={"number"}/>

            <input placeholder={"name"}
                   value={data.name ?? ""}
                   onChange={(e) =>
                       setData((prev) => ({
                           ...prev,
                           name: e.target.value === "" ? undefined : e.target.value
                       }))}
            />

            <input placeholder={"email"}
                   value={data.email ?? ""}
                   onChange={(e) =>
                       setData((prev) => ({
                           ...prev,
                           email: e.target.value === "" ? undefined : e.target.value
                       }))}/>


            <button onClick={addUser}>Add</button>
            <button onClick={() => window.location.href="/get"}>next</button>
        </>)
}