# QuanLyVoucher

Backend mini project for voucher management, organized by module:

- `domain`: core entities and repository contracts
- `application`: use cases, DTOs, validation, business rules
- `persistence`: JPA entities and Spring Data repositories
- `infrastructure`: adapters that connect domain to persistence
- `presentation`: REST controllers and API error handling
- `api`: Spring Boot entry point

## Current scope

This first step implements voucher management:

- Create voucher
- Update voucher
- Delete voucher
- List vouchers
- Search voucher by code

## Run

1. Create the MySQL database `quanlyvoucher`
2. Import the SQL file from the assignment
3. Update `api/src/main/resources/application.yaml` if your database credentials are different
4. Run the Spring Boot app from the `api` module

## Voucher endpoints

- `GET /vouchers`
- `POST /vouchers`
- `PUT /vouchers/{id}`
- `DELETE /vouchers/{id}`
- `GET /vouchers/search?code=ABC`

## Notes

- Response format follows the assignment style:
  - `success`
  - `message`
  - `data`
- Validation covers:
  - unique voucher code
  - discount percent from 1 to 100
  - quantity >= 0
  - expired date must be in the future
