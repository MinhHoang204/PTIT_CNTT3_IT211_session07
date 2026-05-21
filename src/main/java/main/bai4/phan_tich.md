# Phân tích xử lý lỗi với @RestControllerAdvice và @AfterThrowing
## Yêu cầu hệ thống
1. Frontend nhận JSON lỗi chuẩn
2. Hệ thống nội bộ ghi log debug
3. Không lộ StackTrace
4. Không viết try-catch lồng nhau trong service

# So sánh
| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|---|---|---|
| Xử lý HTTP Response | Có | Không |
| Đổi JSON trả về | Có | Không |
| Đổi HTTP Status | Có | Không |
| Audit log | Hạn chế | Rất tốt |
| Theo dõi method lỗi | Không mạnh | Có |
| Phù hợp frontend API | Rất phù hợp | Không |

# Kết luận
## @RestControllerAdvice
Dùng để:
- Gom lỗi
- Chuẩn hóa JSON
- Trả HTTP status
- Ẩn StackTrace

## @AfterThrowing
Dùng để:
- Audit log
- Debug nội bộ
- Theo dõi exception
- Theo dõi method gây lỗi

# Kiến trúc tối ưu
Service ném exception
↓
@AfterThrowing ghi log nội bộ
↓
Exception tiếp tục được ném lên
↓
@RestControllerAdvice trả JSON chuẩn cho frontend

# Lợi ích
- Clean Architecture
- Tách biệt concern
- Không code try-catch lặp
- Không rò rỉ thông tin nội bộ
- Dễ bảo trì và mở rộng