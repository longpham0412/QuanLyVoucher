# QuanLyVoucher

Dự án backend quản lý voucher được tách theo kiến trúc nhiều lớp, dễ mở rộng và dễ bảo trì.

## 1. Mục tiêu dự án

Ứng dụng hiện tại hỗ trợ các chức năng chính:

- Thêm voucher mới
- Cập nhật voucher
- Xóa voucher
- Xem danh sách voucher
- Tìm kiếm voucher theo `code`
- Tạo user
- Xem danh sách user
- Ghi nhận voucher đã được sử dụng
- Xem danh sách voucher usage

## 2. Cấu trúc thư mục

Project được tổ chức theo các module sau:

- `api`: điểm khởi động Spring Boot
- `application`: chứa `dto` và `usecase`
- `domain`: chứa `entities`, `exception`, `repository`
- `infrastructure`: chứa `adapters`, `mapper`, `entities`, `repositories`
- `presentation`: chứa `controller` và `advice`

### Chi tiết từng phần

- `application/dto/request`: dữ liệu đầu vào cho API
- `application/dto/response`: dữ liệu trả về cho API
- `application/dto/usecase`: xử lý nghiệp vụ
- `domain/entities`: entity nghiệp vụ cốt lõi
- `domain/exception`: exception nghiệp vụ
- `domain/repository`: interface repository của domain
- `presentation/controller`: các REST API controller
- `presentation/advice`: xử lý exception toàn cục
- `infrastructure/entities`: entity phục vụ JPA
- `infrastructure/repositories`: Spring Data JPA repository
- `infrastructure/mapper`: map giữa domain và JPA entity
- `infrastructure/adapters`: implement repository interface của domain

## 3. Yêu cầu môi trường

Trước khi chạy project, cần có:

- JDK 8 hoặc cao hơn
- Maven
- IntelliJ IDEA hoặc IDE tương tự
- MySQL
- Database tên `quanlyvoucher`

## 4. Cấu hình database

Mở file:

- `api/src/main/resources/application.yaml`

Kiểm tra thông tin sau:

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`
- `spring.datasource.driver-class-name`

Ví dụ hiện tại:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/quanlyvoucher?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: root
    password:
    driver-class-name: com.mysql.cj.jdbc.Driver
```

Nếu máy bạn dùng user hoặc password khác, hãy sửa lại cho đúng.

## 5. Tạo database

Nếu chưa có database, tạo bằng MySQL:

```sql
CREATE DATABASE quanlyvoucher;
```

Sau đó import file SQL của đề bài vào database này để có dữ liệu mẫu và cấu trúc bảng.

## 6. Chạy project trong IntelliJ

### Cách 1: chạy trực tiếp từ file main

1. Mở file:
   - `api/src/main/java/api/QuanLyVoucherApplication.java`
2. Đợi IntelliJ load xong Maven
3. Bấm nút `Run` màu xanh ở cạnh hàm `main()`

### Cách 2: tạo Run Configuration

1. Vào `Run > Edit Configurations...`
2. Bấm `+`
3. Chọn `Application`
4. Điền:
   - `Main class`: `api.QuanLyVoucherApplication`
   - `Use classpath of module`: `api`
5. Bấm `Run`

## 7. Kiểm tra ứng dụng đã chạy chưa

Nếu chạy thành công, console sẽ hiện dòng tương tự:

```text
Tomcat initialized with port(s): 8081
```

Nghĩa là server đang chạy tại:

```text
http://localhost:8081
```

## 8. Cách test API bằng Postman

### 8.1. Test thêm voucher

- Method: `POST`
- URL: `http://localhost:8081/vouchers`
- Body: `raw` -> `JSON`

```json
{
  "code": "SUMMER10",
  "discountPercent": 10,
  "quantity": 100,
  "expiredDate": "2026-12-31",
  "status": "ACTIVE"
}
```

### 8.2. Test xem danh sách voucher

- Method: `GET`
- URL: `http://localhost:8081/vouchers`

### 8.3. Test tìm voucher theo code

- Method: `GET`
- URL: `http://localhost:8081/vouchers/search?code=SUMMER10`

### 8.4. Test cập nhật voucher

- Method: `PUT`
- URL: `http://localhost:8081/vouchers/1`
- Body: `raw` -> `JSON`

```json
{
  "code": "SUMMER15",
  "discountPercent": 15,
  "quantity": 80,
  "expiredDate": "2026-12-31",
  "status": "ACTIVE"
}
```

### 8.5. Test xóa voucher

- Method: `DELETE`
- URL: `http://localhost:8081/vouchers/1`

### 8.6. Test tạo user

- Method: `POST`
- URL: `http://localhost:8081/users`
- Body: `raw` -> `JSON`

```json
{
  "fullName": "Nguyen Van A",
  "email": "a@gmail.com",
  "phone": "0123456789"
}
```

### 8.7. Test dùng voucher

Trước khi test phải có:

- `userId` hợp lệ
- `voucherId` hợp lệ
- voucher còn hạn
- voucher đang ở trạng thái `ACTIVE`
- số lượng voucher lớn hơn `0`

- Method: `POST`
- URL: `http://localhost:8081/voucher-usages`
- Body: `raw` -> `JSON`

```json
{
  "userId": 1,
  "voucherId": 1
}
```

### 8.8. Xem danh sách voucher usage

- Method: `GET`
- URL: `http://localhost:8081/voucher-usages`

## 9. Format response

API trả về theo dạng:

```json
{
  "success": true,
  "message": "Create voucher successfully",
  "data": {}
}
```

Nếu có lỗi, `success` sẽ là `false` và `data` sẽ là `null`.

## 10. Một số lỗi thường gặp

- `Cannot load driver class: com.mysql.cj.jdbc.Driver`
  - Lỗi dependency MySQL hoặc chưa reload Maven
- `Access denied for user`
  - Sai username/password MySQL
- `Communications link failure`
  - MySQL chưa chạy
- `Voucher not found`
  - Gửi sai `id` voucher
- `User not found`
  - Gửi sai `id` user
- `Voucher inactive`
  - Voucher không ở trạng thái `ACTIVE`
- `Voucher expired`
  - Voucher đã hết hạn

## 11. Ghi chú

- Module chạy chính của project là `api`
- `GlobalExceptionHandler` nằm trong `presentation/advice`
- Project đang làm theo từng lớp rõ ràng để dễ mở rộng về sau

