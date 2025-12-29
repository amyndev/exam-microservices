import { useEffect, useState } from 'react';
import { api } from '../lib/api';
import { Card, CardHeader, CardTitle, CardContent } from "@/components/ui/card";
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { LogOut, RefreshCcw, ShoppingCart } from "lucide-react";
import { useNavigate } from 'react-router-dom';

export default function Dashboard() {
    const [products, setProducts] = useState([]);
    const [orders, setOrders] = useState([]);
    const [activeTab, setActiveTab] = useState('inventory');
    const navigate = useNavigate();

    // Order Form
    const [customerId, setCustomerId] = useState('C1');
    const [productId, setProductId] = useState('');
    const [quantity, setQuantity] = useState(1);
    const [price, setPrice] = useState(0);

    useEffect(() => {
        fetchProducts();
        fetchOrders();
    }, []);

    const fetchProducts = async () => {
        try {
            const res = await api.get('/inventory-service/products/query');
            setProducts(res.data);
        } catch (error) {
            console.error(error);
        }
    };

    const fetchOrders = async () => {
        try {
            const res = await api.get('/order-service/orders/query');
            setOrders(res.data);
        } catch (error) {
            console.error(error);
        }
    };

    const createOrder = async (e) => {
        e.preventDefault();
        try {
            await api.post('/order-service/orders/commands/create', {
                customerId, productId, quantity, price
            });
            alert('Order Created!');
            fetchOrders();
        } catch (error) {
            alert('Failed to create order');
            console.error(error);
        }
    };

    const handleLogout = () => {
        localStorage.removeItem('access_token');
        navigate('/login');
    };

    return (
        <div className="p-8 space-y-8 max-w-6xl mx-auto">
            <div className="flex justify-between items-center">
                <h1 className="text-3xl font-bold tracking-tight">Microservices Dashboard</h1>
                <Button variant="outline" onClick={handleLogout}>
                    <LogOut className="mr-2 h-4 w-4" /> Logout
                </Button>
            </div>

            <div className="flex space-x-4 border-b pb-4">
                <Button variant={activeTab === 'inventory' ? "default" : "ghost"} onClick={() => setActiveTab('inventory')}>Inventory</Button>
                <Button variant={activeTab === 'orders' ? "default" : "ghost"} onClick={() => setActiveTab('orders')}>Orders</Button>
            </div>

            {activeTab === 'inventory' && (
                <Card>
                    <CardHeader>
                        <CardTitle className="flex justify-between">
                            Inventory List
                            <Button size="sm" variant="outline" onClick={fetchProducts}><RefreshCcw className="h-4 w-4" /></Button>
                        </CardTitle>
                    </CardHeader>
                    <CardContent>
                        <Table>
                            <TableHeader>
                                <TableRow>
                                    <TableHead>ID</TableHead>
                                    <TableHead>Name</TableHead>
                                    <TableHead>Price</TableHead>
                                    <TableHead>Quantity</TableHead>
                                </TableRow>
                            </TableHeader>
                            <TableBody>
                                {products.map((p) => (
                                    <TableRow key={p.id}>
                                        <TableCell>{p.id}</TableCell>
                                        <TableCell>{p.name}</TableCell>
                                        <TableCell>{p.price}</TableCell>
                                        <TableCell>{p.quantity}</TableCell>
                                    </TableRow>
                                ))}
                            </TableBody>
                        </Table>
                    </CardContent>
                </Card>
            )}

            {activeTab === 'orders' && (
                <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
                    <Card className="md:col-span-2">
                        <CardHeader>
                            <CardTitle className="flex justify-between">
                                Orders List
                                <Button size="sm" variant="outline" onClick={fetchOrders}><RefreshCcw className="h-4 w-4" /></Button>
                            </CardTitle>
                        </CardHeader>
                        <CardContent>
                            <Table>
                                <TableHeader>
                                    <TableRow>
                                        <TableHead>ID</TableHead>
                                        <TableHead>Product</TableHead>
                                        <TableHead>Status</TableHead>
                                        <TableHead>Price</TableHead>
                                    </TableRow>
                                </TableHeader>
                                <TableBody>
                                    {orders.map((o) => (
                                        <TableRow key={o.id}>
                                            <TableCell>{o.id}</TableCell>
                                            <TableCell>{o.productId}</TableCell>
                                            <TableCell>{o.status}</TableCell>
                                            <TableCell>{o.price}</TableCell>
                                        </TableRow>
                                    ))}
                                </TableBody>
                            </Table>
                        </CardContent>
                    </Card>

                    <Card>
                        <CardHeader>
                            <CardTitle>New Order</CardTitle>
                        </CardHeader>
                        <CardContent>
                            <form onSubmit={createOrder} className="space-y-4">
                                <div className="space-y-2">
                                    <Label>Product ID</Label>
                                    <Input value={productId} onChange={e => setProductId(e.target.value)} placeholder="Product ID" />
                                </div>
                                <div className="space-y-2">
                                    <Label>Price</Label>
                                    <Input type="number" value={price} onChange={e => setPrice(Number(e.target.value))} />
                                </div>
                                <div className="space-y-2">
                                    <Label>Quantity</Label>
                                    <Input type="number" value={quantity} onChange={e => setQuantity(Number(e.target.value))} />
                                </div>
                                <Button type="submit" className="w-full">
                                    <ShoppingCart className="mr-2 h-4 w-4" /> Place Order
                                </Button>
                            </form>
                        </CardContent>
                    </Card>
                </div>
            )}
        </div>
    );
}
