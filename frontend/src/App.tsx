import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Sidebar from './components/Sidebar';
import Header from './components/Header';
import Footer from './components/Footer';
import DemoBanner from './components/DemoBanner';
import DashboardPage from './pages/DashboardPage';
import CustomerOverviewPage from './pages/CustomerOverviewPage';
import MarketingPage from './pages/MarketingPage';
import SalesPage from './pages/SalesPage';
import ImplementationPage from './pages/ImplementationPage';
import HypercarePage from './pages/HypercarePage';
import SupportPage from './pages/SupportPage';
import EngineeringPage from './pages/EngineeringPage';
import FeatureUsagePage from './pages/FeatureUsagePage';
import FeatureRequestsPage from './pages/FeatureRequestsPage';
import BugTicketsPage from './pages/BugTicketsPage';
import CustomerFeedbackPage from './pages/CustomerFeedbackPage';
import './App.css';

function App() {
  return (
    <Router>
      <div className="flex min-h-screen bg-gray-50 dark:bg-gray-900">
        <Sidebar />
        <div className="flex-1 ml-64 flex flex-col">
          <DemoBanner />
          <Header />
          <main className="flex-1">
            <Routes>
              <Route path="/" element={<DashboardPage />} />
              <Route path="/customers" element={<CustomerOverviewPage />} />
              <Route path="/marketing" element={<MarketingPage />} />
              <Route path="/sales" element={<SalesPage />} />
              <Route path="/implementation" element={<ImplementationPage />} />
              <Route path="/hypercare" element={<HypercarePage />} />
              <Route path="/support" element={<SupportPage />} />
              <Route path="/engineering" element={<EngineeringPage />} />
              <Route path="/feature-usage" element={<FeatureUsagePage />} />
              <Route path="/feature-requests" element={<FeatureRequestsPage />} />
              <Route path="/bugs" element={<BugTicketsPage />} />
              <Route path="/feedback" element={<CustomerFeedbackPage />} />
            </Routes>
          </main>
          <Footer />
        </div>
      </div>
    </Router>
  );
}

export default App;
