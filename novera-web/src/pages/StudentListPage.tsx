import {useState, useEffect} from 'react';
import {useNavigate} from 'react-router-dom';
import {api} from '../api/client';
import {Button} from "@/components/ui/button.tsx";
import {Input} from '@/components/ui/input.tsx';
import {Table, TableBody, TableCell, TableHead, TableHeader, TableRow} from '@/components/ui/table.tsx';
import {Card, CardContent, CardHeader, CardTitle} from "@/components/ui/card.tsx";

interface Student {
    id: number;
    firstName: string;
    lastName: string;
    email: string;
    grade: string;
    status: string;
    admissionDate: string;
}

interface PageResponse {
    content: Student[];
    totalPages: number;
    number: number; // Current page (0-indexed)
    totalElements: number;
}

export function StudentListPage() {
    const navigate = useNavigate();
    const [students, setStudents] = useState<Student[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    // Pagination & Search State
    const [page, setPage] = useState(0);
    const [totalPages, setTotalPages] = useState(0);
    const [search, setSearch] = useState('');
    const [searchInput, setSearchInput] = useState('');

    const fetchStudents = async () => {
        setLoading(true);
        setError(null);
        try {
            const res = await api.get('students/search', {
                params: {
                    search: search,
                    page: page,
                    size: 10,
                    sort: 'id,asc'
                }
            });
            const data: PageResponse = res.data;
            setStudents(data.content);
            setTotalPages(data.totalPages);
        } catch (err: any) {
            setError(err.response?.data?.message || 'Failed to fetch students');
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchStudents();
    }, [page, search]);

    const handleSearch = (e: React.FormEvent) => {
        e.preventDefault();
        setSearch(searchInput);
        setPage(0); // Reset to first page on new search
    };

    return (
        <div className="space-y-6">
            <div className="flex justify-between items-center">
                <h1 className="text-3xl font-bold">Student Management</h1>
                <Button onClick={() => navigate('/students/form')}>Add New Student</Button>
            </div>

            {/* Search Bar */}
            <Card>
                <CardContent className="pt-6">
                    <form onSubmit={handleSearch} className="flex gap-4">
                        <Input
                            placeholder="Search by name or email..."
                            value={searchInput}
                            onChange={(e) => setSearchInput(e.target.value)}
                            className="max-w-sm"
                        />
                        <Button type="submit">Search</Button>
                        {(search || page > 0) && (
                            <Button type="button" variant="outline" onClick={() => {
                                setSearch('');
                                setSearchInput('');
                                setPage(0);
                            }}>
                                Clear
                            </Button>
                        )}
                    </form>
                </CardContent>
            </Card>

            {/* Data Table */}
            <Card>
                <CardHeader>
                    <CardTitle>Students
                        ({totalPages > 0 ? (page * 10) + 1 : 0}-{Math.min((page + 1) * 10, students.length)} of {students.length} on
                        this page)</CardTitle>
                </CardHeader>
                <CardContent>
                    {loading ? (
                        <p className="text-center py-4 text-gray-500">Loading students...</p>
                    ) : error ? (
                        <p className="text-center py-4 text-red-500">{error}</p>
                    ) : students.length === 0 ? (
                        <p className="text-center py-4 text-gray-500">No students found.</p>
                    ) : (
                        <Table>
                            <TableHeader>
                                <TableRow>
                                    <TableHead>ID</TableHead>
                                    <TableHead>Name</TableHead>
                                    <TableHead>Email</TableHead>
                                    <TableHead>Grade</TableHead>
                                    <TableHead>Status</TableHead>
                                    <TableHead>Admission Date</TableHead>
                                </TableRow>
                            </TableHeader>
                            <TableBody>
                                {students.map((student) => (
                                    <TableRow key={student.id}>
                                        <TableCell>{student.id}</TableCell>
                                        <TableCell>{student.firstName} {student.lastName}</TableCell>
                                        <TableCell>{student.email}</TableCell>
                                        <TableCell>{student.grade}</TableCell>
                                        <TableCell>
                      <span className={`px-2 py-1 rounded text-xs font-medium ${
                          student.status === 'ACTIVE' ? 'bg-green-100 text-green-800' : 'bg-red-100 text-red-800'
                      }`}>
                        {student.status}
                      </span>
                                        </TableCell>
                                        <TableCell>{student.admissionDate}</TableCell>
                                    </TableRow>
                                ))}
                            </TableBody>
                        </Table>
                    )}
                </CardContent>
            </Card>

            {/* Pagination Controls */}
            <div className="flex justify-center gap-4">
                <Button
                    variant="outline"
                    disabled={page === 0}
                    onClick={() => setPage(p => p - 1)}
                >
                    Previous
                </Button>
                <span className="flex items-center text-sm text-gray-600">
          Page {page + 1} of {totalPages || 1}
        </span>
                <Button
                    variant="outline"
                    disabled={page >= totalPages - 1}
                    onClick={() => setPage(p => p + 1)}
                >
                    Next
                </Button>
            </div>
        </div>
    );
}