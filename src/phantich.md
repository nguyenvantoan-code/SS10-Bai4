# Phân tích cấu hình Logback cho Dev và Production

## Môi trường Development (Dev)

Mục đích:
- Hỗ trợ lập trình viên theo dõi luồng xử lý ngay trên màn hình Console.
- Dễ debug và kiểm tra lỗi trong quá trình phát triển.
- Hiển thị nhiều thông tin chi tiết nên sử dụng mức log DEBUG.

Đặc điểm:
- Log in trực tiếp ra Console.
- Không cần lưu trữ lâu dài.
- Ưu tiên khả năng quan sát và phát triển nhanh.

## Môi trường Production (Prod)

Mục đích:
- Lưu trữ lịch sử hoạt động của hệ thống để phục vụ giám sát và điều tra sự cố.
- Không làm đầy ổ cứng máy chủ.
- Giảm lượng log không cần thiết bằng cách chỉ ghi từ mức INFO trở lên.

Đặc điểm:
- Log được ghi ra file app.log.
- Tự động xoay vòng (Rotation) khi file vượt quá 10MB.
- File cũ được nén và lưu trữ tối đa 30 ngày.
- Hạn chế log DEBUG để tối ưu hiệu năng và dung lượng lưu trữ.

## So sánh

| Tiêu chí | Dev | Prod |
|-----------|------|------|
| Nơi lưu log | Console | File |
| Log Level | DEBUG | INFO |
| Mục đích | Debug, phát triển | Giám sát, vận hành |
| Lưu lịch sử | Không bắt buộc | Bắt buộc |
| Rotation | Không cần | Có |
| Nén log | Không cần | Có |