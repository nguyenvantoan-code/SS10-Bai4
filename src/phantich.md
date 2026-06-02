# Phân tích: Vì sao không dùng System.out.println() trên Production

- Không lưu trữ lịch sử log:
    - System.out.println() chỉ in ra console.
    - Khi ứng dụng restart hoặc server gặp sự cố, toàn bộ thông tin đã in có thể bị mất.
    - Khó điều tra nguyên nhân lỗi sau khi sự cố xảy ra.

- Không hỗ trợ phân cấp mức độ log:
    - Không phân biệt được INFO, DEBUG, WARN, ERROR.
    - Khó lọc và tìm kiếm các lỗi quan trọng trong hệ thống lớn.

- Hiệu năng và khả năng quản lý kém:
    - Không hỗ trợ ghi log ra file, database hoặc hệ thống giám sát tập trung.
    - Không thể cấu hình bật/tắt log theo môi trường (Development, Test, Production).
    - Khó theo dõi và bảo trì khi số lượng log tăng lên.