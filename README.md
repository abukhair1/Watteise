# WattWise — Smart Electricity Usage Predictor

WattWise is a household electricity tracking dashboard with a Java 17 / Spring Boot REST API and a React + TypeScript frontend.

## Project structure
- `src/`: Spring Boot backend
- `database/schema.sql`: MySQL schema
- `frontend/`: React + Vite dashboard

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+
- Node.js 18+

## 1. Start the backend
From the repository root, configure your MySQL credentials if needed:

Windows CMD:
```bat
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
```

Then run:
```bash
mvn spring-boot:run
```

Backend API: `http://localhost:8080`

## 2. Start the frontend
Open a second terminal:
```bash
cd frontend
npm install
npm run dev
```

Open the Vite URL shown in the terminal (normally `http://localhost:5173`).

The frontend uses `http://localhost:8080` by default. To change it, create `frontend/.env.local`:
```env
VITE_API_BASE_URL=http://localhost:8080
```

## API endpoints
- `GET /api/health`
- `GET /api/readings?homeName=Home`
- `POST /api/readings`
- `GET /api/readings/summary?homeName=Home`

POST body:
```json
{
  "homeName": "Home",
  "readingMonth": "2026-12",
  "units": 245,
  "ratePerUnit": 8.50
}
```

## Dashboard features
- Monthly electricity reading entry
- Consumption, estimated bill and monthly average summaries
- Usage trend chart
- Simple next-month outlook based on recent monthly averages
- Bill estimator and energy-saving tips

## Current limitations
- The next-month outlook is a basic average, not a machine-learning prediction.
- The app is designed for local development and has not yet been deployed.
- MagicPath dashboard integration is pending because the connected MagicPath external-agent API quota is currently exhausted.
- Configure CORS to specific trusted origins before production use.
