# Security Review - WearItNow

## Current state

- Web security currently permits broad paths in `SecurityConfig`:
  - `"/api/**"`
  - `"/v0/**"`
- Method-level protection (`@PreAuthorize`) exists in many services and is currently the main access control mechanism.
- CORS currently allows `*` for all origins, methods, and headers.

## Risks

- If any service method misses `@PreAuthorize`, endpoint can become public by accident.
- Broad `permitAll` makes authorization behavior hard to reason about and test.
- Open CORS is unsafe for production environments.

## Proposed endpoint policy (recommended)

### Public endpoints

- `POST /api/auth/login`
- `POST /api/auth/register`
- `POST /api/auth/verify-otp`
- `POST /api/auth/forgot-password`
- `POST /api/auth/verify-forgot-password-otp`
- `POST /api/auth/refresh`
- `POST /api/auth/introspect`
- `GET /api/products/**`
- `GET /api/categories/**`
- `GET /api/payments/payment-types`
- `GET /` (home)

### Authenticated user endpoints

- Cart/favorite/comment/order self-service endpoints
- `GET /api/users/myInfo`
- `PUT /api/users/change-password/{id}` (with ownership check)

### Staff/Director endpoints

- Inventory, category, supplier, price, discount management
- Product create/update/delete
- Notification management

### Director-only endpoints

- Statistics endpoints
- Role/permission management

## Implementation plan

1. Replace broad `permitAll` with explicit `requestMatchers` for public endpoints only.
2. Keep `@PreAuthorize` checks in services (defense in depth).
3. Add integration tests for:
   - anonymous -> `401`
   - authenticated without role -> `403`
   - right role -> `2xx`
4. Restrict CORS allowed origins per environment (dev vs prod).

## Secret management checklist

- Do not keep credentials in `application.properties`.
- Use env vars in local, Docker, and CI/CD.
- Rotate previously exposed credentials and keys:
  - database
  - SMTP app password
  - Cloudinary key
  - GHN token
  - Google OAuth client secret
  - JWT signer key
