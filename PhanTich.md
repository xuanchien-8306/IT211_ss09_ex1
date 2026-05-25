Phân tích việc không dùng System.out.println() trên Production

- Không lưu được lịch sử log:
  Khi server tắt hoặc restart thì toàn bộ dữ liệu in ra console sẽ mất, rất khó debug lỗi.

- Khó quản lý và tìm kiếm:
  System.out.println() chỉ in text đơn giản, không có mức độ log như INFO, ERROR, WARN để lọc log.

- Không ghi đầy đủ thông tin lỗi:
  Khi hệ thống nhiều người dùng, dùng println khó biết lỗi xảy ra ở đâu, user nào gây lỗi và thời gian nào.