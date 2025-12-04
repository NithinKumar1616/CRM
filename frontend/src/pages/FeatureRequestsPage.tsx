import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function FeatureRequestsPage() {
  const [requests, setRequests] = useState<any[]>([]);

  useEffect(() => {
    api.get('/requests').then((res) => setRequests(res.data));
  }, []);

  const exportCSV = () => {
    const headers = ['Title', 'Description', 'Upvotes'];
    const rows = requests.map(r => [r.title, r.description, r.upvotes]);
    const csv = [headers, ...rows].map(row => row.join(',')).join('\n');
    const blob = new Blob([csv], { type: 'text/csv' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'feature-requests.csv';
    a.click();
  };

  const totalUpvotes = requests.reduce((sum, r) => sum + (r.upvotes || 0), 0);

  return (
    <div className="p-6">
      <div className="flex justify-between items-center mb-6">
        <div>
          <h1 className="text-3xl font-bold mb-2">Feature Requests</h1>
          <p className="text-gray-600 dark:text-gray-400">Customer feature requests and voting</p>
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
          title="Total Requests"
          value={requests.length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Total Upvotes"
          value={totalUpvotes}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Avg Upvotes"
          value={requests.length > 0 ? Math.round(totalUpvotes / requests.length) : 0}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <AIInsights module="feature-requests" />
    </div>
  );
}




