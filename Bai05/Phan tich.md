# PHÂN TÍCH BÀI 5

## 1. Thiết kế luồng xử lý

### Tầng Controller
- Nhận request từ client.
- Nhận thông tin giao dịch gồm:
    - địa chỉ ví
    - số tiền
- Gọi TransactionService để xử lý.
- Không chứa logic validate hoặc xử lý lỗi.

### Tầng AOP
- Kiểm tra dữ liệu đầu vào trước khi giao dịch:
    - Số tiền âm
    - Địa chỉ ví quá ngắn
    - Giao dịch vượt quá 10000 USD
- Ghi log hệ thống.
- Ném exception khi phát hiện dữ liệu không hợp lệ hoặc giao dịch rủi ro cao.
- Bóc tách hoàn toàn logic kiểm duyệt khỏi tầng Service.

### Tầng Service
- Chỉ chứa logic nghiệp vụ chính.
- Thực hiện cập nhật giao dịch.
- Không chứa:
    - validate
    - log
    - try-catch phức tạp
    - kiểm tra giao dịch lớn

### Tầng GlobalExceptionHandler
- Gom toàn bộ exception của hệ thống.
- Trả JSON lỗi chuẩn HTTP 400.
- Không để lộ stack trace nội bộ.

---

## 2. Vai trò của Aspect trong hệ thống

Aspect giúp:
- Tách biệt logic phụ khỏi business logic.
- Giảm lặp mã kiểm tra giao dịch.
- Dễ bảo trì và mở rộng hệ thống.
- Giữ cho TransactionService sạch và ngắn gọn.

Aspect thực hiện:
- Kiểm tra tiền âm.
- Kiểm tra địa chỉ ví.
- Chặn giao dịch lớn hơn 10000 USD.
- Ghi log giám sát giao dịch.