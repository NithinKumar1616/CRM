import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function ImplementationPage() {
  const [projects, setProjects] = useState<any[]>([]);

  useEffect(() => {
    api.get('/implementation/projects').then((res) => setProjects(res.data));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Implementation</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Track implementation projects</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Active Projects"
          value={projects.filter(p => p.status === 'ACTIVE').length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Total Projects"
          value={projects.length}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="Completed"
          value={projects.filter(p => p.status === 'COMPLETED').length}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <AIInsights module="implementation" />
    </div>
  );
}




