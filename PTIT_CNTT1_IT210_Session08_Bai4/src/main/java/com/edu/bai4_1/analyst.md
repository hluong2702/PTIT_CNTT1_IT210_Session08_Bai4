1. Xác định Input/Output
   Input: Đối tượng UserRegistrationDto chứa username, password, và confirmPassword.

Output: * Hợp lệ: Chấp nhận đăng ký, trả về thông báo thành công.

Không hợp lệ: Trả về lỗi Validation (thường là lỗi 400) kèm lời nhắn "Mật khẩu xác nhận không khớp".

2. Hai giải pháp kỹ thuật
   Giải pháp 1: Xử lý thủ công tại Controller/Service
   Sử dụng lệnh if (!dto.getPassword().equals(dto.getConfirmPassword())) ngay trong logic xử lý.

Ưu điểm: Cực kỳ nhanh, dễ hiểu cho người mới bắt đầu.

Nhược điểm: Làm bẩn Controller, khó tái sử dụng cho các màn hình khác như "Đổi mật khẩu".

Giải pháp 2: Class-Level Custom Annotation
Tạo một Annotation (ví dụ: @PasswordMatch) đặt ngay trên đầu Class DTO thay vì đặt ở từng Field.

Ưu điểm: Tách biệt hoàn toàn logic kiểm tra khỏi logic nghiệp vụ (Separation of Concerns).

Nhược điểm: Cần kiến thức về Java Reflection để đọc dữ liệu từ các Field bên trong Class.

Phần 2: So sánh & Lựa chọn
Boilerplate code :
- If-else : Thấp (viết trực tiếp)
- Class-Level Annotation : Trung bình (cần tạo Interface & Validator)
Khả năng tái sử dụng : 
- If-else : Rất thấp (phải copy code if-else)
- Class-Level Annotation : Rất cao (chỉ cần gắn @PasswordMatch lên DTO khác)
Separation of Concerns
- If-else : Vi phạm (Logic validation nằm trong logic xử lý)
- Class-Level Annotation : Tuân thủ tuyệt đối
Tính chuyên nghiệp
- If-else : Phù hợp dự án nhỏ/mì ăn liền
- Class-Level Annotation : Chuẩn dự án lớn, FinTech, Enterprise
  => Chốt giải pháp: Giải pháp 2 (Class-Level Annotation) là lựa chọn tối ưu để đảm bảo tính Clean Code và khả năng mở rộng.