import React from 'react';
import ReactDOM from 'react-dom/client';
import {createBrowserRouter, RouterProvider} from 'react-router-dom';
import './index.css';
import {Layout} from './components/Layout';
import {HomePage} from './pages/HomePage';
import {StudentListPage} from './pages/StudentListPage';
import {LoginPage} from './pages/LoginPage';
import {ProtectedRoute} from './components/ProtectedRoute';
import {StudentPage} from "@/pages/StudentPage.tsx";

const router = createBrowserRouter([
    {
        path: '/login',
        element: <LoginPage/>,
    },
    {
        path: '/',
        element: (
            <ProtectedRoute>
                <Layout/>
            </ProtectedRoute>
        ),
        children: [
            {index: true, element: <HomePage/>},
            {path: 'students', element: <StudentPage/>},
            {path: 'student-list', element: <StudentListPage/>},],
    },
]);

ReactDOM.createRoot(document.getElementById('root')!).render(
    <React.StrictMode>
        <RouterProvider router={router}/>
    </React.StrictMode>
);