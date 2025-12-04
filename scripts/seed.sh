#!/bin/bash

echo "Waiting for services to be healthy..."

# Wait for API Gateway
echo "Waiting for API Gateway..."
for i in {1..60}; do
  if curl -s http://localhost:8080/actuator/health | grep -q '"status":"UP"'; then
    echo "API Gateway is healthy"
    break
  fi
  if [ $i -eq 60 ]; then
    echo "API Gateway failed to become healthy"
    exit 1
  fi
  sleep 2
done

# Wait for all services
SERVICES=(
  "http://localhost:8081/actuator/health|auth-service"
  "http://localhost:8082/actuator/health|customer-service"
  "http://localhost:8083/actuator/health|marketing-service"
  "http://localhost:8084/actuator/health|sales-service"
  "http://localhost:8085/actuator/health|implementation-service"
  "http://localhost:8086/actuator/health|hypercare-service"
  "http://localhost:8087/actuator/health|support-service"
  "http://localhost:8088/actuator/health|engineering-service"
  "http://localhost:8089/actuator/health|feature-usage-service"
  "http://localhost:8090/actuator/health|feature-requests-service"
  "http://localhost:8091/actuator/health|bugs-service"
  "http://localhost:8092/actuator/health|feedback-service"
  "http://localhost:8093/actuator/health|ai-insights-service"
)

for service in "${SERVICES[@]}"; do
  IFS='|' read -r url name <<< "$service"
  echo "Waiting for $name..."
  for i in {1..60}; do
    if curl -s "$url" | grep -q '"status":"UP"'; then
      echo "$name is healthy"
      break
    fi
    if [ $i -eq 60 ]; then
      echo "$name failed to become healthy, continuing anyway..."
    fi
    sleep 2
  done
done

echo ""
echo "Seeding data..."

# Seed auth
echo "Seeding auth service..."
curl -X POST http://localhost:8080/api/auth/seed -H "Content-Type: application/json" || echo "Auth seed failed"

# Seed customers
echo "Seeding customer service..."
curl -X POST http://localhost:8080/api/customers/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/customers.json || echo "Customer seed failed"

# Seed marketing
echo "Seeding marketing service..."
curl -X POST http://localhost:8080/api/marketing/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/marketing.json || echo "Marketing seed failed"

# Seed sales
echo "Seeding sales service..."
curl -X POST http://localhost:8080/api/sales/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/sales.json || echo "Sales seed failed"

# Seed implementation
echo "Seeding implementation service..."
curl -X POST http://localhost:8080/api/implementation/seed \
  -H "Content-Type: application/json" \
  -d '[]' || echo "Implementation seed failed"

# Seed hypercare
echo "Seeding hypercare service..."
curl -X POST http://localhost:8080/api/hypercare/seed \
  -H "Content-Type: application/json" \
  -d '[]' || echo "Hypercare seed failed"

# Seed support
echo "Seeding support service..."
curl -X POST http://localhost:8080/api/support/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/support.json || echo "Support seed failed"

# Seed engineering
echo "Seeding engineering service..."
curl -X POST http://localhost:8080/api/engineering/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/engineering.json || echo "Engineering seed failed"

# Seed feature usage
echo "Seeding feature usage service..."
curl -X POST http://localhost:8080/api/usage/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/feature_usage.json || echo "Feature usage seed failed"

# Seed feature requests
echo "Seeding feature requests service..."
curl -X POST http://localhost:8080/api/requests/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/feature_requests.json || echo "Feature requests seed failed"

# Seed bugs
echo "Seeding bugs service..."
curl -X POST http://localhost:8080/api/bugs/seed \
  -H "Content-Type: application/json" \
  -d @scripts/seed/bugs.json || echo "Bugs seed failed"

# Seed feedback
echo "Seeding feedback service..."
curl -X POST http://localhost:8080/api/feedback/seed \
  -H "Content-Type: application/json" \
  -d '[]' || echo "Feedback seed failed"

echo ""
echo "Seed complete!"
echo ""
echo "You can now:"
echo "1. Open http://localhost:5173 in your browser"
echo "2. Test the API: curl http://localhost:8080/api/overview/metrics"
echo "3. Test customers: curl http://localhost:8080/api/customers"

