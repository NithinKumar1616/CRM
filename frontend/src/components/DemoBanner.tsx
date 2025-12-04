export default function DemoBanner() {
  const isDemo = import.meta.env.VITE_DEMO === 'true' || import.meta.env.DEMO === 'true';
  
  if (!isDemo) return null;

  return (
    <div className="bg-yellow-500 text-black text-center py-2 px-4">
      <strong>Demo Mode</strong> - This is a demonstration environment
    </div>
  );
}




