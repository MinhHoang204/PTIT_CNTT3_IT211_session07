# Phân tích bài toán OTP Security bằng AOP
## Input
- amount
- toUser
- otp

## Output
- OTP hợp lệ -> giao dịch thành công
- OTP sai/null/rỗng -> lỗi bảo mật

# Vấn đề của cách làm cũ
Logic:
if (!verifyOtp(otp))
bị lặp ở nhiều method:
- withdraw
- transfer
- các transaction mới trong tương lai
Hậu quả:
- Code duplication
- Code tangling
- Dễ quên validate
- Khó bảo trì

# Tại sao dùng Custom Annotation tốt hơn Pointcut theo tên hàm?
## Pointcut theo tên hàm
Ví dụ:
execution(* *withdraw*(..))
Phụ thuộc vào tên method:
- Đổi tên method -> mất bảo mật
- Method mới không match -> quên check OTP
- Có thể match nhầm method không cần OTP

## Custom Annotation
Ví dụ: @RequiresOTP
Ưu điểm:
- Khai báo rõ ràng nghiệp vụ
- Không phụ thuộc tên method
- Dễ mở rộng
- Giảm lỗi copy-paste
- Tuân thủ Separation of Concerns

# Giải pháp
- Tạo annotation @RequiresOTP
- Aspect quét annotation
- Validate OTP tập trung tại một nơi
- Ném RuntimeException nếu OTP:
    - null
    - rỗng
    - không hợp lệ
Business logic được tách biệt hoàn toàn khỏi security logic.