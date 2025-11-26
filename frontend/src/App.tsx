import './App.css'
import {BrowserRouter, Route, Routes} from "react-router-dom";
import MainPage from "./pages/MainPage.tsx";
import GetPage from "./pages/GetPage.tsx";

function App() {

  return (
    <BrowserRouter>
        <Routes>
            <Route path={"/"} element={<MainPage/>}/>
            <Route path={"/get"} element={<GetPage/>}/>
        </Routes>

    </BrowserRouter>
  )
}

export default App
