# Thiết kế luồng xử lý hệ thống giao dịch

## Sơ đồ phân lớp xử lý

```text
Client (Postman / Frontend)
            |
            v
-----------------------------
|     TransactionController |
-----------------------------
            |
            v
-----------------------------
|      TransactionAspect    |
|  - Validate dữ liệu       |
|  - Kiểm tra số tiền       |
|  - Kiểm tra địa chỉ ví    |
|  - Ghi log                |
-----------------------------
            |
            v
-----------------------------
|     TransactionService    |
|  - Xử lý giao dịch        |
|  - Logic cốt lõi          |
-----------------------------
            |
            v
-----------------------------
| GlobalExceptionHandler    |
| - Bắt exception           |
| - Trả JSON lỗi chuẩn      |
-----------------------------
Vai trò từng tầng
1. Controller Layer
Nhiệm vụ
Nhận request từ client.
Nhận dữ liệu JSON từ @RequestBody.
Gọi xuống Service để xử lý.
Trả response về cho client.
Không nên làm
Không validate phức tạp.
Không ghi log.
Không xử lý try-catch rườm rà.
Ví dụ
@PostMapping
public ResponseEntity<?> create(
        @RequestBody TransactionRequest request
) {
    return ResponseEntity.ok(
            service.performTransaction(request)
    );
}
2. AOP Layer (Aspect)
Nhiệm vụ
Chặn request trước khi chạy Service.
Validate dữ liệu:
Số tiền âm.
Ví quá ngắn.
Giao dịch lớn hơn 10,000 USD.
Ghi log hệ thống.
Ném exception nếu vi phạm nghiệp vụ.
Lợi ích
Tách logic phụ khỏi Service.
Code sạch hơn.
Dễ bảo trì và tái sử dụng.
Ví dụ
@Before("execution(* ...performTransaction(..))")
3. Service Layer
Nhiệm vụ
Chỉ chứa business logic chính.
Xử lý giao dịch cốt lõi.
Không nên làm
Không validate.
Không ghi log.
Không xử lý exception phức tạp.
Ví dụ
public String performTransaction(TransactionRequest request) {
    return "Giao dịch thành công";
}
4. GlobalExceptionHandler
Nhiệm vụ
Bắt toàn bộ exception.
Chuyển lỗi thành JSON thống nhất.
Không để lộ stacktrace.
Response mẫu
{
  "status": 400,
  "message": "Địa chỉ ví không hợp lệ"
}
Kết luận
Controller → nhận request và trả response.
AOP → validate + ghi log + chặn lỗi.
Service → chỉ giữ business logic.
GlobalExceptionHandler → gom lỗi thành JSON chuẩn.

Kiến trúc này giúp:

Code sạch.
Không try-catch lồng nhau.
Dễ bảo trì.
Bảo mật thông tin hệ thống.