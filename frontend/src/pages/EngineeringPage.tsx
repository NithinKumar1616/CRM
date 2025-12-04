import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function EngineeringPage() {
  const [metrics, setMetrics] = useState<any>(null);

  useEffect(() => {
    api.get('/engineering/pr-metrics').then((res) => setMetrics(res.data));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Engineering Intelligence</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Engineering metrics and PR tracking</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Open PRs"
          value={metrics?.openPRs || 0}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Failing Builds"
          value={metrics?.failingBuilds || 0}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
        <KpiCard
          title="Sprint Readiness"
          value={`${metrics?.sprintReadiness || 0}%`}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
      </div>

      <AIInsights module="engineering" />
    </div>
  );
}




