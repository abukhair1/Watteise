# WattWise Backend

Java 17 + Spring Boot 3 + MySQL REST API starter for the Smart Electricity Usage Predictor.

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+

## Run
1. Create the database using `database/schema.sql` (or let the app create it).
2. Set DB credentials if needed:
   - Windows CMD: `set DB_USERNAME=root`
   - Windows CMD: `set DB_PASSWORD=your_password`
3. From this folder run: `mvn spring-boot:run`

Default connection: `jdbc:mysql://localhost:3306/wattwise`, user `root`, blank password. Change environment variables for your setup.

## API
- `GET /api/health`
- `GET /api/readings?homeName=Home`
- `POST /api/readings`
- `GET /api/readings/summary?homeName=Home`

POST example:
```json
{
  "homeName": "Home",
  "readingMonth": "2026-12",
  "units": 245,
  "ratePerUnit": 8.50
}
```

A home can have only one reading per month. Duplicate submissions return HTTP 409.
The summary endpoint returns total units, total bill, average monthly units, and latest reading details.

## Notes
- The predictor UI can estimate the next month from historical usage; this backend currently provides readings and summary data.
- Configure CORS origins narrowly before production deployment.
- This starter has not yet been connected to the MagicPath dashboard or deployed.
