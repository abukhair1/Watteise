# WattWise Frontend

Responsive React + TypeScript + Vite dashboard.

## Run locally
```bash
cd frontend
npm install
npm run dev
```

The dashboard expects the Spring Boot API at `http://localhost:8080`. Override with `VITE_API_BASE_URL`, for example `VITE_API_BASE_URL=http://localhost:8080 npm run dev`.

## Current features
- Live API health/error handling through readings and summary requests
- Monthly reading entry form with duplicate/validation feedback
- Consumption and bill summary cards
- Usage trend chart and simple recent-month average outlook
- Usage history preview, bill estimator, and energy-saving tips

The frontend is not deployed yet. Run it locally after starting the backend and MySQL.
