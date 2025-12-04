import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function BugTicketsPage() {
  const [bugs, setBugs] = useState<any[]>([]);

  useEffect(() => {
    api.get('/bugs').then((res) => setBugs(res.data));
  }, []);

  const exportCSV = () => {
    const headers = ['Title', 'Description', 'Status', 'Severity'];
    const rows = bugs.map(b => [b.title, b.description, b.status, b.severity]);
    const csv = [headers, ...rows].map(row => row.join(',')).join('\n');
    const blob = new Blob([csv], { type: 'text/csv' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'bugs.csv';
    a.click();
  };

  return (
    <div className="p-6">
      <div className="flex justify-between items-center mb-6">
        <div>
          <h1 className="text-3xl font-bold mb-2">Bug Tickets</h1>
          <p className="text-gray-600 dark:text-gray-400">Track and manage bug reports</p>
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
          title="Total Bugs"
          value={bugs.length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Open Bugs"
          value={bugs.filter(b => b.status === 'OPEN').length}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
        <KpiCard
          title="Resolved"
          value={bugs.filter(b => b.status === 'RESOLVED').length}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
      </div>

      <AIInsights module="bugs" />
    </div>
  );
}




