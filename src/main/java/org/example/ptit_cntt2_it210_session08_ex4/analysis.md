1. Xác định Input/Output
Input: Một đối tượng DTO chứa 3 trường: username, password, và confirmPassword.
Output:
Hợp lệ: Cho phép đi tiếp nếu password khớp hoàn toàn với confirmPassword.
Thất bại: Trả về lỗi Validation thông báo "Mật khẩu xác nhận không khớp".

2. Hai giải pháp kỹ thuật
Giải pháp 1: Sử dụng lệnh if-else ngay trong Controller để so sánh chuỗi.

Giải pháp 2: Viết một Class-Level Annotation gắn trên đầu Class DTO để tự động kiểm tra trước khi vào Controller.

3. So sánh
Boilerplate code:
Giải pháp 1: Thấp (chỉ vài dòng if-else).
Giải pháp 2: Cao hơn (cần tạo interface và class validator).

Khả năng tái sử dụng:
Giải pháp 1: Thấp (phải viết lại ở mọi Controller)
Giải pháp 2: Cao (gắn lên bất kỳ DTO nào cần so sánh)

Separation of Concerns:
Giải pháp 1: Vi phạm (Controller phải làm cả việc validate)
Giải pháp 2: Tuân thủ tốt (Logic validate nằm riêng biệt).

-> Giải pháp 2 là tối ưu nhất