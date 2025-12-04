import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function HypercarePage() {
  const [sessions, setSessions] = useState<any[]>([]);

  useEffect(() => {
    api.get('/hypercare/sessions').then((res) => setSessions(res.data));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Hypercare</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Post-implementation support sessions</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Active Sessions"
          value={sessions.filter(s => s.status === 'ACTIVE').length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Total Sessions"
          value={sessions.length}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Completed"
          value={sessions.filter(s => s.status === 'COMPLETED').length}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <AIInsights module="hypercare" />
    </div>
  );
}




