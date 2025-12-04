interface KpiCardProps {
  title: string;
  value: string | number;
  delta?: string;
  gradient: string;
}

export default function KpiCard({ title, value, delta, gradient }: KpiCardProps) {
  return (
    <div className="rounded-xl p-6 shadow-lg" style={{ background: gradient }}>
      <h3 className="text-sm font-medium text-white/80 mb-2">{title}</h3>
      <div className="text-3xl font-bold text-white mb-1">{value}</div>
      {delta && (
        <div className="text-sm text-white/70">{delta}</div>
      )}
    </div>
  );
}




