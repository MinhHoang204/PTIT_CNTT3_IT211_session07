# Thiết kế kiến trúc xử lý giao dịch bằng AOP
## Mục tiêu
Tầng Service phải sạch tuyệt đối:
- Không validate
- Không logging
- Không security checking
- Không try-catch

Chỉ giữ logic nghiệp vụ cốt lõi.
# Phân lớp trách nhiệm
## Controller
- Nhận HTTP Request
- Gọi Service
- Trả Response

## AOP Layer
Xử lý:
- Validation dữ liệu
- Chặn giao dịch lớn
- Logging
- Monitoring
- Throw Exception

## Service
Chỉ xử lý:
- Logic giao dịch cốt lõi

## GlobalExceptionHandler
- Gom toàn bộ exception
- Trả JSON chuẩn
- Ẩn StackTrace nội bộ

# Custom Exception
## HighRiskException
Dùng khi:
- Giao dịch > 10,000 USD

## InvalidAddressException
Dùng khi:
- Ví nhận không hợp lệ

# Luồng xử lý
Client
↓
Controller
↓
Aspect validate + logging
↓
Service core logic
↓
Database

Nếu có lỗi:
Aspect ném Exception
↓
GlobalExceptionHandler
↓
JSON HTTP 400

# Lợi ích
- Clean Architecture
- Tách biệt concern
- Dễ mở rộng
- Dễ bảo trì
- Service cực gọn
- Không lặp code