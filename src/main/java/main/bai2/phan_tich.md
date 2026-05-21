# Phân tích lỗi SecurityAspect
## Vấn đề
Aspect bảo mật chỉ in thông báo lỗi bằng System.out.println()
nhưng không ngắt luồng thực thi.
Do đó, sau khi @Before Advice chạy xong,
Spring AOP vẫn tiếp tục gọi phương thức gốc addProduct().
Hậu quả:
- User không có quyền vẫn thêm được dữ liệu
- Vi phạm nguyên tắc bảo mật hệ thống

## Nguyên nhân
@Before Advice chỉ chạy trước method target.
Nó không tự động chặn method target nếu không có Exception xảy ra.
Lệnh System.out.println() chỉ ghi log,
không ảnh hưởng tới flow thực thi chương trình.

## Giải pháp
Nếu user không phải ADMIN:
- Ném RuntimeException hoặc AccessDeniedException
- Exception sẽ cắt ngay flow xử lý
- Method addProduct() sẽ không được gọi

## Kết quả
Hệ thống đảm bảo:
- Chỉ ADMIN mới được phép gọi add*
- User không hợp lệ sẽ bị chặn hoàn toàn