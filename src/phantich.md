# Phân tích Log Levels

## 1. Áp dụng mã giảm giá thành công
- Mức log: INFO
- Lý do:
  - Đây là luồng xử lý bình thường của hệ thống.
  - Dùng để theo dõi hoạt động thành công.

## 2. Người dùng nhập mã hết hạn hoặc mã không hợp lệ
- Mức log: WARN
- Lý do:
  - Đây là lỗi nghiệp vụ do dữ liệu đầu vào của người dùng.
  - Hệ thống vẫn hoạt động bình thường.
  - Không cần xử lý khẩn cấp nhưng nên ghi nhận để theo dõi.

## 3. Mất kết nối Database hoặc lỗi hệ thống
- Mức log: ERROR
- Lý do:
  - Đây là lỗi nghiêm trọng từ hệ thống.
  - Có thể làm chức năng hoạt động sai hoặc ngừng hoạt động.
  - Cần được ưu tiên kiểm tra và khắc phục.