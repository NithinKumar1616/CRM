import { useState, useEffect } from 'react';

export default function ConnectedBadge() {
  const [connected, setConnected] = useState(false);
  const [lastSync, setLastSync] = useState<number | null>(null);

  useEffect(() => {
    const checkHealth = async () => {
      try {
        const response = await fetch('http://localhost:8080/actuator/health');
        if (response.ok) {
          setConnected(true);
          setLastSync(Date.now());
        } else {
          setConnected(false);
        }
      } catch (error) {
        setConnected(false);
      }
    };

    checkHealth();
    const interval = setInterval(checkHealth, 30000);
    return () => clearInterval(interval);
  }, []);

  const getTimeAgo = () => {
    if (!lastSync) return 'never';
    const seconds = Math.floor((Date.now() - lastSync) / 1000);
    if (seconds < 60) return `${seconds}s ago`;
    return `${Math.floor(seconds / 60)}m ago`;
  };

  return (
    <div className="flex items-center gap-2">
      <span className={connected ? 'text-green-500' : 'text-red-500'}>
        {connected ? '🟢' : '🔴'}
      </span>
      <span className="text-sm">
        {connected ? `Connected • last sync: ${getTimeAgo()}` : 'Disconnected • retry'}
      </span>
    </div>
  );
}

