# Trasng — Full-stack CRM Platform

A fully runnable monorepo where every UI page is implemented as an independent Spring Boot microservice with a React frontend that calls an API Gateway. Everything runs with Docker Compose and is seeded via scripts.

## Quick Start

1. **Start all services:**
   ```bash
   docker-compose up --build -d
   ```

2. **Seed the database:**
   ```bash
   ./scripts/seed.sh
   ```
   (or `sh ./scripts/seed.sh` if needed)

3. **Open the application:**
   - Frontend: http://localhost:5173
   - API Gateway: http://localhost:8080
   - RabbitMQ Management: http://localhost:15672 (admin/admin)

## Architecture

### Backend Services

- **api-gateway** (8080) - Spring Cloud Gateway routing all requests
- **auth-service** (8081) - JWT authentication
- **customer-service** (8082) - Customer management
- **marketing-service** (8083) - Marketing campaigns and A/B tests
- **sales-service** (8084) - Sales pipeline and deals
- **implementation-service** (8085) - Implementation projects
- **hypercare-service** (8086) - Post-implementation support
- **support-service** (8087) - Support tickets
- **engineering-service** (8088) - Engineering metrics and PRs
- **feature-usage-service** (8089) - Feature usage tracking
- **feature-requests-service** (8090) - Feature requests and voting
- **bugs-service** (8091) - Bug tracking
- **feedback-service** (8092) - Customer feedback
- **ai-insights-service** (8093) - AI-powered insights

### Infrastructure

- **PostgreSQL** (5432) - Shared database with separate schemas per service
- **RabbitMQ** (5672/15672) - Message broker for async events

### Frontend

- **React + Vite + TypeScript** (5173) - Modern SPA with Tailwind CSS
- All pages implemented with KPI cards, charts, and AI insights

## Smoke Tests

After starting services and seeding, test with:

```bash
# Overview metrics
curl http://localhost:8080/api/overview/metrics

# Customers
curl http://localhost:8080/api/customers

# Marketing A/B tests
curl http://localhost:8080/api/marketing/ab-tests

# Engineering metrics
curl http://localhost:8080/api/engineering/pr-metrics
```

Expected outputs:
- `totalCustomers: 12`
- `hardwareUnits: 186`
- `productAdoption: 12500`
- `openPRs: 12`
- `failingBuilds: 1`
- `sprintReadiness: 78`
- 8 open support tickets
- 5 bugs
- 12 feature requests

## API Endpoints

### Authentication
- `POST /api/auth/login` - Login (returns JWT token)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/seed` - Seed admin user (admin@trasng.local / Trasng123!)

### Customers
- `GET /api/customers` - List all customers
- `GET /api/customers/:id` - Get customer by ID
- `POST /api/customers` - Create customer (publishes `customer.created` event)
- `POST /api/customers/seed` - Seed customers

### Marketing
- `GET /api/marketing/campaigns` - List campaigns
- `GET /api/marketing/ab-tests` - List A/B tests
- `POST /api/marketing/seed` - Seed marketing data

### Sales
- `GET /api/sales/deals` - List deals
- `GET /api/sales/pipeline` - Get sales pipeline
- `POST /api/sales/seed` - Seed sales data

### Support
- `GET /api/support/tickets?status=open` - Get tickets
- `POST /api/support/tickets` - Create ticket
- `POST /api/support/seed` - Seed tickets

### Engineering
- `GET /api/engineering/pr-metrics` - Get PR metrics
- `POST /api/engineering/seed` - Seed PRs

### Feature Usage
- `GET /api/usage/top` - Top features
- `GET /api/usage/summary` - Usage summary
- `POST /api/usage/seed` - Seed usage data

### Feature Requests
- `GET /api/requests` - List requests
- `POST /api/requests` - Create request
- `POST /api/requests/:id/vote` - Vote for request
- `POST /api/requests/seed` - Seed requests

### Bugs
- `GET /api/bugs` - List bugs
- `POST /api/bugs` - Create bug
- `PATCH /api/bugs/:id` - Update bug
- `POST /api/bugs/seed` - Seed bugs

### Feedback
- `GET /api/feedback` - List feedback
- `POST /api/feedback` - Create feedback
- `POST /api/feedback/seed` - Seed feedback

### AI Insights
- `GET /api/ai/insights/:module` - Get insights for module

### Overview
- `GET /api/overview/metrics` - Aggregated KPIs

## RabbitMQ Events

The system uses RabbitMQ with a durable topic exchange `trasng.exchange`:

- `customer.created` - Published when a new customer is created
- `ticket.created` - Published when a support ticket is created
- `sale.closed` - Published when a sale is closed
- `feature.used` - Published when a feature is used
- `request.created` - Published when a feature request is created

## Frontend Pages

All pages are accessible via the sidebar:

1. Dashboard - Overview with KPIs and charts
2. Customer Overview - Customer management with CSV export
3. Marketing - Campaigns and A/B tests
4. Sales - Sales pipeline and revenue
5. Implementation - Implementation projects
6. Hypercare - Post-implementation sessions
7. Support Dashboard - Support tickets
8. Engineering Intelligence - PR metrics and engineering KPIs
9. Product Feature Usage - Feature adoption tracking
10. Feature Requests - Feature requests with voting
11. Bug Tickets - Bug tracking with CSV export
12. Customer Feedback - Customer reviews and ratings

Each page includes:
- KPI cards with gradient backgrounds
- Charts (Recharts)
- Purple AI Insights box
- ConnectedBadge in header (pings `/health` every 30s)

## Development

### Prerequisites

- Docker and Docker Compose
- Node.js 20+ (for local frontend development)
- Maven 3.9+ (for local backend development)

### Local Development

To run services locally (without Docker):

1. Start PostgreSQL and RabbitMQ:
   ```bash
   docker-compose up postgres rabbitmq -d
   ```

2. Run each Spring Boot service:
   ```bash
   cd backend/<service-name>
   mvn spring-boot:run
   ```

3. Run frontend:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

### Building

Each service has a `Dockerfile` and can be built independently:

```bash
cd backend/<service-name>
docker build -t trasng-<service-name> .
```

## Environment Variables

Default development credentials (change for production):

- `POSTGRES_PASSWORD=postgres`
- `JWT_SECRET=trasng-jwt-secret-key-change-in-production`
- `RABBITMQ_USER=admin`
- `RABBITMQ_PASSWORD=admin`

See `.env.example` for all variables.

## Security Notes

⚠️ **IMPORTANT**: Before deploying to production:

1. Rotate all default passwords
2. Change `JWT_SECRET` to a strong, random value
3. Enable HTTPS/TLS
4. Implement proper authentication/authorization
5. Review and harden security configurations
6. Set up proper secrets management

The generated system is meant for **local development and demo purposes only**. For production deployment, follow the guidelines in `DEV-TO-DO.md`.

## Troubleshooting

### Services not starting

1. Check Docker logs: `docker-compose logs <service-name>`
2. Verify ports are not in use: `lsof -i :<port>`
3. Ensure PostgreSQL and RabbitMQ are healthy: `docker-compose ps`

### Seed script fails

1. Wait longer for services to be healthy (increase retry count in script)
2. Check service logs for errors
3. Manually test health endpoints: `curl http://localhost:8080/health`

### Frontend not connecting

1. Verify API Gateway is running: `curl http://localhost:8080/health`
2. Check browser console for CORS errors
3. Verify `baseURL` in `frontend/src/services/api.ts`

## License

This project is for demonstration purposes.

---

**Final Notes:**

- Security reminder: rotate default seeded passwords and JWT_SECRET before production.
- The generated system is meant for local dev and demo; for production follow DEV-TO-DO.md.
- If any heavy infra fails in local (e.g., RabbitMQ), provide a fallback local in-memory stub for event publishing so the UI still shows seeded data.




