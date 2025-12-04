import { useState, useEffect } from 'react';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

interface Customer {
  id: number;
  name: string;
  email: string;
  region: string;
  status: string;
  hardwareUnits: number;
}

export default function CustomerOverviewPage() {
  const [customers, setCustomers] = useState<Customer[]>([]);

  useEffect(() => {
    api.get('/customers').then((res) => setCustomers(res.data));
  }, []);

  const exportCSV = () => {
    const headers = ['Name', 'Email', 'Region', 'Status', 'Hardware Units'];
    const rows = customers.map(c => [c.name, c.email, c.region, c.status, c.hardwareUnits]);
    const csv = [headers, ...rows].map(row => row.join(',')).join('\n');
    const blob = new Blob([csv], { type: 'text/csv' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'customers.csv';
    a.click();
  };

  const regionData = customers.reduce((acc: any, c) => {
    acc[c.region] = (acc[c.region] || 0) + 1;
    return acc;
  }, {});

  const chartData = Object.entries(regionData).map(([region, count]) => ({
    region,
    customers: count,
  }));

  const totalHardware = customers.reduce((sum, c) => sum + (c.hardwareUnits || 0), 0);
  const activeCustomers = customers.filter(c => c.status === 'ACTIVE').length;

  return (
    <div className="p-6">
      <div className="flex justify-between items-center mb-6">
        <div>
          <h1 className="text-3xl font-bold mb-2">Customer Overview</h1>
          <p className="text-gray-600 dark:text-gray-400">Manage and track all customers</p>
        </div>
        <button
          onClick={exportCSV}
          className="px-4 py-2 bg-blue-500 text-white rounded-lg hover:bg-blue-600"
        >
          Export CSV
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Total Customers"
          value={customers.length}
          delta={`${activeCustomers} active`}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Hardware Units"
          value={totalHardware}
          delta="Across all customers"
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Regions"
          value={Object.keys(regionData).length}
          delta="Active regions"
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <div className="bg-white dark:bg-gray-800 rounded-xl p-6 shadow-lg mb-6">
        <h2 className="text-xl font-bold mb-4">Customers by Region</h2>
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="region" />
            <YAxis />
            <Tooltip />
            <Legend />
            <Bar dataKey="customers" fill="#8884d8" />
          </BarChart>
        </ResponsiveContainer>
      </div>

      <AIInsights module="customers" />
    </div>
  );
}




