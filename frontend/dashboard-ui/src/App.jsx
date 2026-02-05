import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import Navbar from './components/layout/Navbar';
import Sidebar from './components/layout/Sidebar';

function App() {
    return (
        <Router>
            <div className="app-container">
                <Navbar />
                <div className="main-content">
                    <Sidebar />
                    <div className="content-area">
                        <Routes>
                            <Route path="/" element={<Dashboard />} />
                        </Routes>
                    </div>
                </div>
            </div>
        </Router>
    );
}

export default App;
