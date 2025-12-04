import { useState, useEffect } from 'react';
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function DashboardPage() {
  const [metrics, setMetrics] = useState<any>(null);

  useEffect(() => {
    api.get('/overview/metrics').then((res) => setMetrics(res.data));
  }, []);

  const chartData = [
    { name: 'Jan', customers: 8, revenue: 800000 },
    { name: 'Feb', customers: 10, revenue: 950000 },
    { name: 'Mar', customers: 12, revenue: 1250000 },
  ];

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Dashboard</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Overview of your CRM platform</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Total Customers"
          value={metrics?.totalCustomers || 0}
          delta="+2 this month"
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Total Revenue"
          value={`$${(metrics?.totalRevenue || 0).toLocaleString()}`}
          delta="+15% from last month"
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Product Adoption"
          value={(metrics?.productAdoption || 0).toLocaleString()}
          delta="+8% growth"
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <div className="bg-white dark:bg-gray-800 rounded-xl p-6 shadow-lg mb-6">
        <h2 className="text-xl font-bold mb-4">Revenue & Customers Trend</h2>
        <ResponsiveContainer width="100%" height={300}>
          <LineChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="name" />
            <YAxis />
            <Tooltip />
            <Legend />
            <Line type="monotone" dataKey="customers" stroke="#8884d8" />
            <Line type="monotone" dataKey="revenue" stroke="#82ca9d" />
          </LineChart>
        </ResponsiveContainer>
      </div>

      <AIInsights module="dashboard" />
    </div>
  );
}




