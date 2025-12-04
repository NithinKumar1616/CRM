import { useState, useEffect } from 'react';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function FeatureUsagePage() {
  const [topFeatures, setTopFeatures] = useState<any[]>([]);
  const [summary, setSummary] = useState<any>(null);

  useEffect(() => {
    api.get('/usage/top').then((res) => setTopFeatures(res.data));
    api.get('/usage/summary').then((res) => setSummary(res.data));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Product Feature Usage</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Track feature adoption and usage</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Total Usage"
          value={summary?.totalUsage?.toLocaleString() || 0}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Features Tracked"
          value={summary?.featureCount || 0}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Top Feature"
          value={topFeatures[0]?.featureName || 'N/A'}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <div className="bg-white dark:bg-gray-800 rounded-xl p-6 shadow-lg mb-6">
        <h2 className="text-xl font-bold mb-4">Top Features</h2>
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={topFeatures.slice(0, 5)}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="featureName" />
            <YAxis />
            <Tooltip />
            <Legend />
            <Bar dataKey="usageCount" fill="#8884d8" />
          </BarChart>
        </ResponsiveContainer>
      </div>

      <AIInsights module="feature-usage" />
    </div>
  );
}




