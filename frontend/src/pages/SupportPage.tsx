import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function SupportPage() {
  const [tickets, setTickets] = useState<any[]>([]);

  useEffect(() => {
    api.get('/support/tickets?status=open').then((res) => setTickets(res.data));
  }, []);

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Support Dashboard</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Customer support ticket management</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Open Tickets"
          value={tickets.length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="High Priority"
          value={tickets.filter(t => t.priority === 'HIGH').length}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
        <KpiCard
          title="Avg Resolution"
          value="2.5h"
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
      </div>

      <AIInsights module="support" />
    </div>
  );
}




