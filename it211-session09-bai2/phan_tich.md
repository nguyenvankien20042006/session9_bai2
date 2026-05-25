# Phân tích cấp độ Log cho các trường hợp trong hệ thống

## 1. Trường hợp áp dụng mã giảm giá thành công → INFO

### Giải thích:

- Đây là luồng xử lý bình thường của hệ thống.
- Người dùng nhập đúng mã và hệ thống hoạt động chính xác.
- Không có lỗi hay bất thường xảy ra.
- INFO được dùng để ghi nhận các hoạt động thông thường nhằm theo dõi hệ thống.

### Mục đích:

- Giúp Dev biết request đã xử lý thành công.
- Hỗ trợ kiểm tra lịch sử thao tác của người dùng.
- Không cần xử lý khẩn cấp.

---

## 2. Trường hợp mã hết hạn hoặc người dùng nhập sai → WARN

### Giải thích:

- Đây là lỗi nghiệp vụ do phía người dùng gây ra.
- Hệ thống vẫn hoạt động bình thường, không bị crash.
- Không ảnh hưởng tới server hay database.
- WARN dùng cho các tình huống bất thường nhưng chưa nghiêm trọng.

### Mục đích:

- Giúp theo dõi các hành vi nhập sai phổ biến.
- Có thể dùng để cải thiện UX hoặc validate dữ liệu.
- Không cần ưu tiên sửa gấp như lỗi hệ thống.

---

## 3. Trường hợp lỗi Database hoặc lỗi logic hệ thống → ERROR

### Giải thích:

- Đây là lỗi nghiêm trọng từ phía hệ thống.
- Có thể khiến chức năng hoạt động sai hoặc ngừng hoạt động.
- Liên quan tới database, server hoặc logic xử lý.
- ERROR dùng để ghi nhận các lỗi cần Dev xử lý ngay.

### Mục đích:

- Giúp Dev nhanh chóng phát hiện lỗi Production.
- Hỗ trợ debug và điều tra nguyên nhân sự cố.
- Là loại log quan trọng nhất trong hệ thống.

---

# Kết luận

| Trường hợp                       | Log Level | Ý nghĩa                    |
|----------------------------------|-----------|----------------------------|
| Xử lý thành công                 | INFO      | Hoạt động bình thường      |
| Người dùng nhập sai / mã hết hạn | WARN      | Cảnh báo lỗi nghiệp vụ     |
| Lỗi database / lỗi hệ thống      | ERROR     | Lỗi nghiêm trọng cần xử lý |
