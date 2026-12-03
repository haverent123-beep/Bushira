# ALIYA Java + MongoDB Backend

Java 21 + Spring Boot + MongoDB Atlas. This replaces the earlier PostgreSQL backend.

## Run locally
1. Install Java 21 and Maven.
2. Copy `.env.example` values into your hosting provider's environment variables (Spring reads env vars directly).
3. Set `MONGODB_URI`, `MONGODB_DATABASE`, `ADMIN_KEY`, and `FRONTEND_URL`.
4. Run: `mvn spring-boot:run`

## Deploy on Render
- New > Web Service > connect this repository
- Runtime: Docker is recommended; alternatively use the Java build/start commands below.
- Build command: `mvn clean package -DskipTests`
- Start command: `java -jar target/aliya-backend-1.0.0.jar`
- Environment: `MONGODB_URI`, `MONGODB_DATABASE=aliya_universe`, `ADMIN_KEY` (long random secret), `FRONTEND_URL` (your deployed Next.js URL).

## API
- `GET /api/health`
- `POST /api/proposal/respond` JSON: `{"name":"Aliya","answer":"yes","message":"..."}` (also accepts `response` instead of `answer`)
- `GET /api/memories`
- `GET /api/admin/dashboard` (requires `X-Admin-Key`)
- `POST /api/admin/memories` (requires `X-Admin-Key`)
- `PUT /api/admin/memories/{id}` (requires `X-Admin-Key`)
- `DELETE /api/admin/memories/{id}` (requires `X-Admin-Key`)
- `POST /api/admin/messages` (requires `X-Admin-Key`)

Admin routes require `X-Admin-Key: <your ADMIN_KEY>`.

## MongoDB Atlas
Create a free-tier cluster if offered in your region, create a database user, allow network access for your hosting provider, and copy the application connection string into `MONGODB_URI`. Replace the username/password placeholders and URL-encode special characters in the password.

## Important security note
This starter uses a shared admin key, not full user login/JWT authentication. Do not put the admin key in public client-side code or expose it in a public repository. For production, add a proper admin login/session flow before opening the admin dashboard to the public.
