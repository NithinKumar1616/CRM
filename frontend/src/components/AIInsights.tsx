import { useState, useEffect } from 'react';
import api from '../services/api';

interface Insights {
  module: string;
  bullets: string[];
  suggestions: string[];
}

interface AIInsightsProps {
  module: string;
}

export default function AIInsights({ module }: AIInsightsProps) {
  const [insights, setInsights] = useState<Insights | null>(null);
  const [loading, setLoading] = useState(true);

  const fetchInsights = async () => {
    setLoading(true);
    try {
      const response = await api.get(`/ai/insights/${module}`);
      setInsights(response.data);
    } catch (error) {
      console.error('Failed to fetch insights:', error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchInsights();
  }, [module]);

  if (loading) {
    return (
      <div className="rounded-xl p-6 bg-gradient-to-r from-purple-500 to-purple-700 text-white">
        <h3 className="text-xl font-bold mb-4">AI Insights</h3>
        <p>Loading insights...</p>
      </div>
    );
  }

  return (
    <div className="rounded-xl p-6 bg-gradient-to-r from-purple-500 to-purple-700 text-white">
      <div className="flex justify-between items-center mb-4">
        <h3 className="text-xl font-bold">AI Insights</h3>
        <button
          onClick={fetchInsights}
          className="px-4 py-2 bg-white/20 rounded-lg hover:bg-white/30 transition"
        >
          Refresh Insights
        </button>
      </div>
      {insights && (
        <>
          <div className="mb-4">
            <h4 className="font-semibold mb-2">Key Findings:</h4>
            <ul className="list-disc list-inside space-y-1 text-sm">
              {insights.bullets.map((bullet, idx) => (
                <li key={idx}>{bullet}</li>
              ))}
            </ul>
          </div>
          <div>
            <h4 className="font-semibold mb-2">Suggestions:</h4>
            <ul className="list-disc list-inside space-y-1 text-sm">
              {insights.suggestions.map((suggestion, idx) => (
                <li key={idx}>{suggestion}</li>
              ))}
            </ul>
          </div>
        </>
      )}
    </div>
  );
}




