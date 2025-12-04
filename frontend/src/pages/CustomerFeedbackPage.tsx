import { useState, useEffect } from 'react';
import KpiCard from '../components/KpiCard';
import AIInsights from '../components/AIInsights';
import api from '../services/api';

export default function CustomerFeedbackPage() {
  const [feedback, setFeedback] = useState<any[]>([]);

  useEffect(() => {
    api.get('/feedback').then((res) => setFeedback(res.data));
  }, []);

  const avgRating = feedback.length > 0
    ? (feedback.reduce((sum, f) => sum + (f.rating || 0), 0) / feedback.length).toFixed(1)
    : 0;

  return (
    <div className="p-6">
      <h1 className="text-3xl font-bold mb-2">Customer Feedback</h1>
      <p className="text-gray-600 dark:text-gray-400 mb-6">Customer reviews and ratings</p>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-6">
        <KpiCard
          title="Total Feedback"
          value={feedback.length}
          gradient="linear-gradient(90deg,#2b9cff,#5b7aff)"
        />
        <KpiCard
          title="Avg Rating"
          value={`${avgRating}/5`}
          gradient="linear-gradient(90deg,#2dd36f,#0aa86c)"
        />
        <KpiCard
          title="5-Star Reviews"
          value={feedback.filter(f => f.rating === 5).length}
          gradient="linear-gradient(90deg,#ff6fa1,#ff3b7a)"
        />
      </div>

      <AIInsights module="feedback" />
    </div>
  );
}




