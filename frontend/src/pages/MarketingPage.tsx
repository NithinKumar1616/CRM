import { useState, useEffect } from 'react';
import { PieChart, Pie, Cell, ResponsiveContainer, Legend, Tooltip } from 'recharts';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function MarketingPage() {
  const [abTests, setAbTests] = useState<any[]>([]);
  const [campaigns, setCampaigns] = useState<any[]>([]);

  useEffect(() => {
    api.get('/marketing/ab-tests').then((res) => setAbTests(res.data));
    api.get('/marketing/campaigns').then((res) => setCampaigns(res.data));
  }, []);

  const chartData = abTests.length > 0 ? [
    { name: 'Variant A', value: abTests[0]?.variantAConversions || 30 },
    { name: 'Variant B', value: abTests[0]?.variantBConversions || 45 },
  ] : [];

  const COLORS = ['#8884d8', '#82ca9d'];

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Marketing</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Campaign performance and A/B testing</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Active Campaigns"
          value={campaigns.length}
          delta="Running now"
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="A/B Tests"
          value={abTests.length}
          delta="In progress"
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Total Conversions"
          value={campaigns.reduce((sum, c) => sum + (c.conversions || 0), 0)}
          delta="This month"
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <div className="bg-white dark:bg-gray-800 rounded-xl p-6 shadow-lg mb-6">
        <h2 className="text-xl font-bold mb-4">A/B Test Results</h2>
        <ResponsiveContainer width="100%" height={300}>
          <PieChart>
            <Pie
              data={chartData}
              cx="50%"
              cy="50%"
              labelLine={false}
              label={({ name, percent }) => `${name}: ${(percent * 100).toFixed(0)}%`}
              outerRadius={80}
              fill="#8884d8"
              dataKey="value"
            >
              {chartData.map((entry, index) => (
                <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
              ))}
            </Pie>
            <Tooltip />
            <Legend />
          </PieChart>
        </ResponsiveContainer>
      </div>

      <AIInsights module="marketing" />
    </div>
  );
}




