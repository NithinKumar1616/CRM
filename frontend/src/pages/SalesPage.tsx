import { useState, useEffect } from 'react';
import { AreaChart, Area, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function SalesPage() {
  const [deals, setDeals] = useState<any[]>([]);

  useEffect(() => {
    api.get('/sales/deals').then((res) => setDeals(res.data));
  }, []);

  const totalRevenue = deals.reduce((sum, d) => sum + parseFloat(d.amount || 0), 0);
  const closedDeals = deals.filter(d => d.status === 'CLOSED').length;

  const chartData = [
    { month: 'Jan', revenue: 300000 },
    { month: 'Feb', revenue: 450000 },
    { month: 'Mar', revenue: 500000 },
  ];

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Sales</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Sales pipeline and revenue tracking</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Total Revenue"
          value={`$${totalRevenue.toLocaleString()}`}
          delta="This quarter"
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Closed Deals"
          value={closedDeals}
          delta="This month"
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Active Deals"
          value={deals.length - closedDeals}
          delta="In pipeline"
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <div className="bg-white dark:bg-gray-800 rounded-xl p-6 shadow-lg mb-6">
        <h2 className="text-xl font-bold mb-4">Revenue Trend</h2>
        <ResponsiveContainer width="100%" height={300}>
          <AreaChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="month" />
            <YAxis />
            <Tooltip />
            <Legend />
            <Area type="monotone" dataKey="revenue" stroke="#8884d8" fill="#8884d8" fillOpacity={0.6} />
          </AreaChart>
        </ResponsiveContainer>
      </div>

      <AIInsights module="sales" />
    </div>
  );
}




