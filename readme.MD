# WearItNow Backend

Backend API cho he thong ban hang thoi trang, xay dung bang Spring Boot.

## Cong nghe chinh

- Java 17
- Spring Boot 3 (Web, Validation, Data JPA, Security OAuth2 Resource Server)
- MySQL
- Redis
- Maven
- WebSocket/STOMP
- Cloudinary, Mail SMTP

## Cau truc tong quan

- `src/main/java/com/wearltnow/controller`: REST API endpoints
- `src/main/java/com/wearltnow/service`: business logic
- `src/main/java/com/wearltnow/repository`: JPA repositories
- `src/main/java/com/wearltnow/model`: entities
- `src/main/resources/application.properties`: app config (doc tu ENV)
- `src/test/java/com/wearltnow`: test classes

## Yeu cau moi truong

- JDK 17+
- Maven 3.9+
- MySQL 8+
- Redis (khuyen nghi de dung day du tinh nang)

## Bien moi truong can thiet

Toan bo secret da duoc doi sang ENV. Ban co the dat trong terminal, CI/CD, Docker, hoac file env cua he thong deploy.

### Bat buoc (de chay on dinh)

- `DBMS_CONNECTION` (vi du: `jdbc:mysql://localhost:3306/wearItnow`)
- `DBMS_USER`
- `DBMS_PASSWORD`
- `SIGNER_KEY`

### Tuy chon (theo tinh nang)

- `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`
- `CLOUDINARY_URL`
- `GHN_API_URL`, `GHN_ACCESS_TOKEN`
- `REDIS_HOST`, `REDIS_PORT`, `REDIS_CACHE_TTL`
- `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`, `GOOGLE_REDIRECT_URI`
- `JPA_DDL_AUTO`, `JPA_SHOW_SQL`
- `VALID_DURATION`, `REFRESHABLE_DURATION`

## Chay local (Maven)

PowerShell:

```powershell
$env:DBMS_CONNECTION="jdbc:mysql://localhost:3306/wearItnow"
$env:DBMS_USER="root"
$env:DBMS_PASSWORD="root"
$env:SIGNER_KEY="replace-with-strong-key"
mvn spring-boot:run
```

Build:

```powershell
mvn clean package -DskipTests
```

## Chay bang Docker

Build image:

```powershell
docker build -t wearltnow:0.0.1 .
```

Run container:

```powershell
docker run --name wearltnow `
  -p 8080:8080 `
  -e DBMS_CONNECTION="jdbc:mysql://host.docker.internal:3306/wearItnow" `
  -e DBMS_USER="root" `
  -e DBMS_PASSWORD="root" `
  -e SIGNER_KEY="replace-with-strong-key" `
  -e REDIS_HOST="host.docker.internal" `
  wearltnow:0.0.1
```

## Security review nhanh (hien trang)

- Hien tai `SecurityConfig` dang permit `"/api/**"` va `"/v0/**"` o web layer.
- Tuy nhien, project da dung `@PreAuthorize` kha day du o service layer:
  - `DIRECTOR`: role management, statistics, mot so nghiep vu quan tri
  - `DIRECTOR` hoac `STAFF`: CRUD cho nhieu module quan tri (category, supplier, price, inventory, ...)
- Khuyen nghi:
  - Chuyen sang whitelist endpoint public thay vi permit tat ca `/api/**`
  - Giu method security de bao ve tang service (defense in depth)
  - Them integration tests cho security regression (401/403)

## Huong cai thien tiep theo

- Tach profile `dev`/`prod` (`application-dev.properties`, `application-prod.properties`)
- Them `.env.example` va huong dan CI/CD secret injection
- Hardening CORS (khong de `*` o production)