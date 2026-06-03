# RIKKEISTORE - Global Exception & Multi-Profile Logging

## 📋 Tổng quan

Hệ thống Khuyến mãi với:
- **Global Exception Handler**: Xử lý tập trung tất cả exceptions, trả về JSON định dạng thống nhất
- **Multi-Profile Logging**: Dev (Console), Prod (File 100MB + auto-rotate)
- **Error Handling**: HTTP 400 (WARN), HTTP 500 (ERROR)

---

## 🏗️ Cấu trúc Project

```
src/main/java/com/re/hackathong/ss9service/
├── entity/
│   ├── Promotion.java      # Mã giảm giá
│   ├── Order.java          # Đơn hàng
│   └── WarehouseKeeper.java, Product.java, UserAccount.java
├── dto/
│   ├── PromotionCreateRequest.java
│   ├── ApplyPromoRequest.java
│   ├── OrderCreateRequest.java
│   ├── ErrorResponse.java
│   └── SuccessResponse.java
├── repository/
│   ├── PromotionRepository.java
│   ├── OrderRepository.java
│   └── ...
├── service/
│   ├── PromotionService.java
│   ├── InventoryService.java
│   └── ...
├── controller/
│   ├── PromotionController.java
│   ├── OrderController.java
│   └── ...
├── exception/
│   └── PromotionException.java
├── aspect/
│   └── PerformanceAspect.java
└── config/
    └── GlobalExceptionHandler.java
```

---

## 🌐 REST API Endpoints

### 1️⃣ **Khuyến mãi (Promotion)**

#### Tạo khuyến mãi mới
```http
POST http://localhost:8080/api/promo
Content-Type: application/json

{
  "code": "SUMMER2024",
  "discountPercent": 20,
  "isActive": true
}
```

**Response (200 Created)**:
```json
{
  "id": 1,
  "code": "SUMMER2024",
  "discountPercent": 20,
  "isActive": true,
  "createdAt": "2026-06-03 10:15:30"
}
```

---

### 2️⃣ **Đơn hàng (Order)**

#### Tạo đơn hàng
```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "totalAmount": 1000000
}
```

**Response (201 Created)**:
```json
{
  "id": 1,
  "totalAmount": 1000000.0,
  "discountAmount": 0.0,
  "finalAmount": 1000000.0,
  "createdAt": "2026-06-03 10:15:45"
}
```

---

### 3️⃣ **Áp dụng khuyến mãi**

#### Áp dụng mã giảm giá cho đơn hàng
```http
POST http://localhost:8080/api/promo/apply
Content-Type: application/json

{
  "orderId": 1,
  "promoCode": "SUMMER2024"
}
```

**Response (200 OK)**:
```json
{
  "id": 1,
  "totalAmount": 1000000.0,
  "discountAmount": 200000.0,
  "finalAmount": 800000.0,
  "createdAt": "2026-06-03 10:15:45"
}
```

---

## ⚠️ Error Handling Examples

### ❌ 1. Mã khuyến mãi không tồn tại (HTTP 400)

```http
POST http://localhost:8080/api/promo/apply
Content-Type: application/json

{
  "orderId": 1,
  "promoCode": "NONEXISTENT"
}
```

**Response (400 Bad Request)**:
```json
{
  "status": 400,
  "errorCode": "PROMO_NOT_FOUND",
  "message": "Không tìm thấy mã khuyến mãi: NONEXISTENT",
  "timestamp": "2026-06-03 10:16:00",
  "path": "/api/promo/apply"
}
```

**Log**:
```
2026-06-03 10:16:00 [main] WARN  com.re.hackathong.ss9service.config.GlobalExceptionHandler - 
[Business Error] PromotionException: Không tìm thấy mã khuyến mãi: NONEXISTENT | 
errorCode: PROMO_NOT_FOUND | path: uri=/api/promo/apply
```

---

### ❌ 2. Mã khuyến mãi hết hạn (HTTP 400) - **BẪY DỮ LIỆU**

```http
POST http://localhost:8080/api/promo/apply
Content-Type: application/json

{
  "orderId": 1,
  "promoCode": "EXPIRED"
}
```

**Response (400 Bad Request)**:
```json
{
  "status": 400,
  "errorCode": "PROMO_EXPIRED",
  "message": "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa",
  "timestamp": "2026-06-03 10:17:00",
  "path": "/api/promo/apply"
}
```

**Log**:
```
2026-06-03 10:17:00 [main] WARN  com.re.hackathong.ss9service.service.PromotionService - 
Bẫy dữ liệu: Mã khuyến mãi đã hết hạn
2026-06-03 10:17:00 [main] WARN  com.re.hackathong.ss9service.config.GlobalExceptionHandler - 
[Business Error] PromotionException: Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa | 
errorCode: PROMO_EXPIRED | path: uri=/api/promo/apply
```

---

### ❌ 3. NullPointerException - Lỗi hệ thống (HTTP 500) - **BẪY DỮ LIỆU**

```http
POST http://localhost:8080/api/promo/apply
Content-Type: application/json

{
  "orderId": 1,
  "promoCode": "CRASH"
}
```

**Response (500 Internal Server Error)**:
```json
{
  "status": 500,
  "message": "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên",
  "timestamp": "2026-06-03 10:18:00",
  "path": "/api/promo/apply"
}
```

**Log**:
```
2026-06-03 10:18:00 [main] ERROR com.re.hackathong.ss9service.service.PromotionService - 
Bẫy dữ liệu: Ném NullPointerException để test Global Exception Handler

2026-06-03 10:18:00 [main] ERROR com.re.hackathong.ss9service.config.GlobalExceptionHandler - 
[System Error] Unhandled exception: Cannot invoke method length() on null object reference | 
Exception Type: NullPointerException | path: uri=/api/promo/apply
java.lang.NullPointerException: Cannot invoke method length() on null object reference
	at com.re.hackathong.ss9service.service.PromotionService.applyPromotion(PromotionService.java:51)
	... (stack trace)
```

---

### ❌ 4. Validation Error (HTTP 400)

```http
POST http://localhost:8080/api/promo
Content-Type: application/json

{
  "code": "BAD",
  "discountPercent": 150,
  "isActive": true
}
```

**Response (400 Bad Request)**:
```json
{
  "status": 400,
  "errorCode": "VALIDATION_ERROR",
  "message": "discountPercent: Phần trăm giảm giá phải <= 100; ",
  "timestamp": "2026-06-03 10:19:00",
  "path": "/api/promo"
}
```

---

## 🔧 Multi-Profile Logging

### **DEV Profile** (Default)

```properties
spring.profiles.active=dev
```

**Behavior**:
- ✅ Log level: **DEBUG**
- ✅ Output: **Console only** (no file)
- ✅ Vào terminal console khi chạy

**Logback Config**:
```xml
<springProfile name="dev">
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        ...
    </appender>
    <root level="DEBUG">
        <appender-ref ref="CONSOLE"/>
    </root>
</springProfile>
```

---

### **PROD Profile**

```properties
spring.profiles.active=prod
```

**Behavior**:
- ✅ Log level: **INFO**  
- ✅ Output: **File only** (no console)
- ✅ Auto-rotate khi file vượt 100MB
- ✅ Nén thành .gz và lưu theo ngày
- ✅ Giữ tối đa 30 ngày

**File Location**: `logs/app.log`, `logs/app-2026-06-03.1.log.gz`, ...

**Logback Config**:
```xml
<springProfile name="prod">
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>logs/app.log</file>
        <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
            <maxFileSize>100MB</maxFileSize>
            <maxHistory>30</maxHistory>
            <totalSizeCap>2GB</totalSizeCap>
        </rollingPolicy>
    </appender>
    <root level="INFO">
        <appender-ref ref="FILE"/>
    </root>
</springProfile>
```

---

## 🚀 Cách chạy

### **Development Mode**
```bash
cd C:\Users\Toan\IdeaProjects\SS9-Service
.\gradlew clean bootRun
# hoặc
.\gradlew clean bootRun --args='--spring.profiles.active=dev'
```

### **Production Mode**
```bash
.\gradlew clean bootRun --args='--spring.profiles.active=prod'
```

---

## 📊 Quy tắc Log Levels

| Level | HTTP Status | Tình huống | Ví dụ |
|-------|------------|-----------|-------|
| **WARN** | 400 | Lỗi nghiệp vụ (Business Error) | Mã khuyến mãi không tồn tại, không hoạt động, validation fail |
| **ERROR** | 500 | Lỗi hệ thống (System Error) | NullPointerException, DB connection lost |
| **INFO** | 200 | Thành công | Tạo khuyến mãi, áp dụng mã thành công |
| **DEBUG** | - | Chi tiết (dev only) | Truyền request parameters |

---

## 🎯 Test Cases

### ✅ Test Case 1: Tạo khuyến mãi thành công
1. POST `/api/promo` với `discountPercent=20`, `isActive=true`
2. **Expected**: HTTP 201, log INFO

### ✅ Test Case 2: Áp dụng khuyến mãi thành công
1. POST `/api/orders` → lấy `orderId`
2. POST `/api/promo` → tạo khuyến mãi
3. POST `/api/promo/apply` với `promoCode` hợp lệ
4. **Expected**: HTTP 200, finalAmount được tính toán đúng, log INFO

### ⚠️ Test Case 3: Mã khuyến mãi không tồn tại
1. POST `/api/promo/apply` với `promoCode` không tồn tại
2. **Expected**: HTTP 400, errorCode=`PROMO_NOT_FOUND`, log WARN

### ⚠️ Test Case 4: Mã khuyến mãi hết hạn (BẪY)
1. POST `/api/promo/apply` với `promoCode=EXPIRED`
2. **Expected**: HTTP 400, errorCode=`PROMO_EXPIRED`, log WARN

### ❌ Test Case 5: NullPointerException (BẪY)
1. POST `/api/promo/apply` với `promoCode=CRASH`
2. **Expected**: HTTP 500, message="Lỗi máy chủ nội bộ...", log ERROR (no stack trace to client)

### ⚠️ Test Case 6: Validation Error
1. POST `/api/promo` với `discountPercent=150`
2. **Expected**: HTTP 400, errorCode=`VALIDATION_ERROR`, log WARN

---

## 📝 Ghi chú quan trọng

1. **Không để lộ Stack Trace cho Client**: HTTP 500 chỉ trả về message thân thiện
2. **Dev vs Prod**: Chỉnh sửa `spring.profiles.active` trong `application.properties`
3. **Log Rotation**: Prod tự động rotate khi vượt 100MB (không cần quản lý manual)
4. **JSON Response**: Toàn bộ error/success đều là JSON (không HTML)

---

## 🔗 Liên kết

- **Global Exception Handler**: `GlobalExceptionHandler.java`
- **Custom Exception**: `PromotionException.java`
- **Logback Config**: `logback-spring.xml`
- **Service Logic**: `PromotionService.java`

