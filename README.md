# ReliefConnect Backend

Spring Boot + MySQL backend for ReliefConnect.

## Local run

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## Environment

The backend reads configuration from environment variables. See `deploy.env.example`.

Important variables:

```env
DB_URL=jdbc:mysql://localhost:3306/reliefconnect_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata
DB_USERNAME=root
DB_PASSWORD=your_password
APP_JWT_SECRET=your_long_random_secret
CORS_ALLOWED_ORIGINS=http://localhost:5173,https://your-frontend-domain.vercel.app
PORT=8080
```

## Deployment notes

- Railway/Render backend: set the variables above in the platform dashboard.
- Vercel frontend: point `VITE_API_BASE_URL` to this backend URL with `/api` at the end.
- CORS must include your deployed frontend domain.

## Current API areas

- Auth: register, login, current user
- Donations: create, read, update, delete, status update
- JWT-secured protected endpoints
