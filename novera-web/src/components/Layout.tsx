import {Link, Outlet, useNavigate} from 'react-router-dom';
import {Button} from '@/components/ui/button';

export function Layout() {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    };

    return (
        <div className="min-h-screen bg-gray-50 flex flex-col">
            <nav className="bg-white border-b border-gray-200 p-4">
                <div className="container mx-auto flex items-center justify-between">
                    <div className="flex items-center gap-6">
                        <Link to="/" className="text-xl font-bold text-blue-700">Novera</Link>
                        <Link to="/students"
                              className="text-gray-600 hover:text-blue-600 font-medium">Students</Link>
                        <Link to="/student-list" className="text-gray-600 hover:text-blue-600 font-medium">Students
                            List</Link>
                    </div>
                    <Button variant="outline" onClick={handleLogout}>Logout</Button>
                </div>
            </nav>
            <main className="container mx-auto p-6 flex-1">
                <Outlet/>
            </main>
        </div>
    );
}