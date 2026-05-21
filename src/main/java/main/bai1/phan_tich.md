## Phân tích vấn đề đo hiệu năng thủ công_
## Vấn đề
Việc chèn code đo thời gian bằng System.currentTimeMillis() vào từng phương thức gây ra:
- Lặp mã (Code Duplication)
- Trộn lẫn logic nghiệp vụ và logging (Code Tangling)
- Khó bảo trì khi cần thay đổi cách logging

## Nguyên tắc thiết kế bị vi phạm
### 1. Single Responsibility Principle (SRP)
Service không chỉ xử lý nghiệp vụ mà còn phải đo hiệu năng.
### 2. Separation of Concerns (SoC)
Logic đo thời gian là cross-cutting concern nhưng lại nằm trực tiếp trong business logic.
### 3. DRY (Don't Repeat Yourself)
Code đo thời gian bị lặp ở nhiều nơi.

## Giải pháp:
Sử dụng Spring AOP với @Around Advice để:
- Tự động đo thời gian thực thi
- Ghi log tập trung
- Không làm ảnh hưởng business logic
- Dễ mở rộng và bảo trì