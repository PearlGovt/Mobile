import logo from './logo.svg';
import './App.css';
import { Route, Routes, useNavigate} from 'react-router-dom';
import List from './components/List';
import Post from './components/Post';
import Update from './components/Update';
import View from './components/View';

function App() {
const navigate = useNavigate();
  
  return (
    <div className="App">
      <button onClick={()=> {navigate("/")}}>Back</button>
      <Routes>

        <Route path='/' element={<List />} />
        <Route path='/post' element={<Post />} />
        <Route path='/update/:putId' element={<Update />} />
        <Route path='/view/:viewId' element={<View />} />

      </Routes>

    </div>
  );
}

export default App;
