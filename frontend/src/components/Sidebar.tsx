import { Link, useLocation } from 'react-router-dom';

const menuItems = [
  { path: '/', label: 'Dashboard' },
  { path: '/customers', label: 'Customer Overview' },
  { path: '/marketing', label: 'Marketing' },
  { path: '/sales', label: 'Sales' },
  { path: '/implementation', label: 'Implementation' },
  { path: '/hypercare', label: 'Hypercare' },
  { path: '/support', label: 'Support Dashboard' },
  { path: '/engineering', label: 'Engineering Intelligence' },
  { path: '/feature-usage', label: 'Product Feature Usage' },
  { path: '/feature-requests', label: 'Feature Requests' },
  { path: '/bugs', label: 'Bug Tickets' },
  { path: '/feedback', label: 'Customer Feedback' },
];

export default function Sidebar() {
  const location = useLocation();

  return (
    <div
      className="w-64 h-screen fixed left-0 top-0 p-6 text-white"
      style={{ background: 'linear-gradient(180deg,#3b2a9a,#8c2faf)' }}
    >
      <h1 className="text-2xl font-bold mb-8">Trasng</h1>
      <nav className="space-y-2">
        {menuItems.map((item) => (
          <Link
            key={item.path}
            to={item.path}
            className={`block px-4 py-2 rounded-lg transition ${
              location.pathname === item.path
                ? 'bg-white/20 font-semibold'
                : 'hover:bg-white/10'
            }`}
          >
            {item.label}
          </Link>
        ))}
      </nav>
    </div>
  );
}




