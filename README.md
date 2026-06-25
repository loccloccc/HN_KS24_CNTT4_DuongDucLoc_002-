# Bài 1 
### prompt 1
```text
Bạn là 1 Java Senior Developer với nhiều năm kinh nghiệm , bạn đang làm về thêm loại bảo hiểm mới (Bảo hiểm nhân thọ , bảo hiểm công ty) , công thanh toán viện phí . Team bạn phải sửa lại dự án cũ : public class ClinicBillingService {
    public Invoice calculateAndPay(Patient patient, VisitRecord visit, String insuranceType, String paymentGateway) {
        if (!patient.isActive()) throw new RuntimeException("Patient record locked");
        
        double totalFee = visit.getBaseFee();
        for (ServiceItem item : visit.getExtraServices()) {
            totalFee += item.getFee();
        }
        
        if (insuranceType != null) {
            if (insuranceType.equals("BHYT")) totalFee = totalFee * 0.2; 
            else if (insuranceType.equals("BaoViet")) totalFee = totalFee - 500000;
        }
        
        if (paymentGateway.equals("VNPay")) {
            System.out.println("Routing to VNPay Health portal...");
        } else if (paymentGateway.equals("Cash")) {
            System.out.println("Print receipt for counter...");
        } else {
            throw new RuntimeException("Payment not supported");
        }
        
        System.out.println("Sending SMS to " + patient.getPhone() + " for billing info...");
        return new Invoice(patient, totalFee, "PAID");
    }
}  
 , bây giờ với kinh nghiệm nhiều năm của bạn , bạn hãy sửa lại hàm code này (không nhất thiết phải sinh ra các file khác) phải đảm bảo rằng việc thêm bảo hiểm mới , thêm cổng thanh toán mới , hoặc thay đổi 1 phần thông báo (từ SMS sang ZALO ) mà không cần chạm vào hay sửa đổi hàm tính toán cốt lõi , không cần cmt vào trong code , sửa lại phần này vào trong src/refactoring
```

 ### prompt 2
 ```text
 Bây giờ bạn hãy tối ưu lại code , tối ưu lại thâutj toán để sau này có thể dễ bào trì code hơn 
```
 ### prompt 3
 ```text
 bây giờ bạn hãy tối ưu code , tạo ít file hơn , mã nguồn rõ ràng hơn
```

 ### phân tích :
 ```text
 - sau lần prompt thứ nhất , AI chưa thể tối ưu được thuật toán nên dẫn đến khó có thể bảo trì code 
```

 # Bài 2 :
 ### prompt 1:
 ```text
 Bạn là 1 Java senior với nhiều năm kinh nghiệm , công việc của bạn ngày hôm nay là debug bảo mật và xử lí hệ thống : package com.rikkei.security;
 
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
 
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 
private final String SECRET_KEY = "rikkei_secret_key_super_secure_do_not_share";
 
    @Overrideprotected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)throws ServletException, IOException {
            
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
           
            String username = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
                    
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // Logic set Authentication vào SecurityContext (đã rút gọn)
            }
        }
        
        filterChain.doFilter(request, response);
    }
}

 đoạn code trên đang gặp 1 sự cố , thay vì trả về lỗi HTTP 401 Unauthorized cùng thông báo Json chuẩn mực khi người dùng sử dụng token sai định dạng thì ở đây server lại bị crash và quang ra lỗi HTPP 500 Unauthorized  : io.jsonwebtoken.MalformedJwtException: JWT strings must contain exactly 2 period characters. Found: 0
   at io.jsonwebtoken.impl.DefaultJwtParser.parse(DefaultJwtParser.java:381)
   at com.rikkei.security.JwtAuthenticationFilter.doFilterInternal(JwtAuthenticationFilter.java:45)
   at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:119)
    với tư cách là 1 trinh viên lâu năm , nhiệm vụ của bạn là tìm ra giải phải để bắt lỗi này 1 cách tập trung , đảm bảo mọi lỗi liên quan đến token đều trả về 1 format JSON đồng nhất (vd : {"error":"INVALID_TOKEN","meseage":"..."})

```

### prompt 2 
```text
tiếp tục là Java Senior , bạn hãy đưa ra giải pháp và giải thích tại sao không nên chỉ dùng try-catch đơn thuần bên trong hàm Filter
```

# Bài 3
### nhiệm vụ 1 : 
### prompt : 
```text
Bạn là 1 Java deverloper senior , sử dụng Java 17 , java spring 3.x để làm dự án . Một chuỗi phòng khám tư nhân vừa tìm đến bạn để xây dựng 1 hệk thống y tế toàn diện có tên là "Rikkei Care" , khách hàng yêu cầu như sau : Quản lí người dùng có 3 role chính : Bênh nhân , bác sĩ , Quản trị viên ; nghiệp vụ tính phí khám : khám tổng quát (200.000 VND) , khám chuyên khoa (350.000 VND ) , phụ phí ngoài giờ : khám sau 17h hoặc cuối tuần thì cộng thêm 30% tổng phí , thẻ thành viên : hạng vàng thì miện phí phụ phí và giảm 10% chuyên khoa , theo dõi lươitj khám : bệnh nhân xem được số thứ tự gọi khám  và cập nhật liên tục trên app . Nhiệm vụ của bạn là : đề xuất về công nghệ cho khách hàng và đưa ra lí do thuyết phục cho khách hàng  (ngắn gọn , dễ hiểu)
```

### Báo cáo :
## Đề xuất công nghệ cho hệ thống Rikkei Care

### 1. Backend

* **Java 17 + Spring Boot 3.x**
* **Spring Security + JWT**
* **Spring Data JPA + Hibernate**

**Lý do:**

* Ổn định, bảo mật cao, phù hợp với hệ thống y tế.
* Dễ mở rộng khi chuỗi phòng khám phát triển thêm chi nhánh.
* Quản lý phân quyền rõ ràng cho Bệnh nhân, Bác sĩ, Quản trị viên.
* Cộng đồng lớn, dễ tuyển dụng nhân sự bảo trì lâu dài.

---

### 2. Database

* **PostgreSQL**

**Lý do:**

* Hiệu năng tốt với dữ liệu y tế lớn.
* Hỗ trợ giao dịch (Transaction) mạnh, đảm bảo tính chính xác khi tính viện phí.
* Miễn phí, ổn định và được nhiều doanh nghiệp sử dụng.

---

### 3. Theo dõi số thứ tự khám thời gian thực

* **WebSocket (Spring WebSocket)**

**Lý do:**

* Bệnh nhân nhận được cập nhật số thứ tự khám ngay lập tức.
* Không cần liên tục tải lại ứng dụng.
* Giảm tải cho hệ thống so với việc gọi API liên tục.

---

### 4. Mobile App

* **Flutter**

**Lý do:**

* Một codebase chạy được cả Android và iOS.
* Tiết kiệm chi phí và thời gian phát triển.
* Giao diện hiện đại, trải nghiệm người dùng tốt.

---

### 5. Triển khai hệ thống

* **Docker**
* **Nginx**
* **Linux Server (Ubuntu)**

**Lý do:**

* Dễ triển khai và mở rộng.
* Giảm rủi ro khi nâng cấp hệ thống.
* Tiết kiệm chi phí vận hành.

---

## Kiến trúc đề xuất

```text
Flutter Mobile App
        |
        |
REST API + WebSocket
        |
Java 17 + Spring Boot 3.x
        |
PostgreSQL Database
```

## Vì sao khách hàng nên chọn công nghệ này?

✅ Bảo mật cao cho dữ liệu bệnh nhân.

✅ Đáp ứng tốt các nghiệp vụ hiện tại:

* Quản lý người dùng.
* Tính phí khám.
* Áp dụng thẻ thành viên.
* Theo dõi lượt khám thời gian thực.

✅ Dễ mở rộng trong tương lai:

* Đặt lịch khám online.
* Thanh toán trực tuyến.
* Hồ sơ bệnh án điện tử.
* Kết nối nhiều chi nhánh phòng khám.

✅ Chi phí hợp lý vì đa số công nghệ đều mã nguồn mở và phổ biến trên thị trường.

### nhận xét :
```text
    Em đồng ý với đề xuất công nghệ cho hệ thống Rikkei Care , tại vì giải pháp đưa ra đã đáp ừng được yêu cầu của khách hàng , hệ thống thì có thể dễ dàng bảo trì và mở rộng trong tương lai
```

### nhiệm vụ 2

### prompt
```text
tiếp tục là 1 java senior , bây giờ bạn hãy bóc tách nghiệp vụ để xác định các thực thể code lõi của hệ DataBase và đưa ra các thuộc tính quan trọng
```
### báo cáo 
Với kinh nghiệm thiết kế hệ thống y tế, trước khi code mình sẽ bóc tách nghiệp vụ thành **Core Domain (thực thể lõi)** thay vì nghĩ ngay đến bảng database.

---

# 1. User (Người dùng)

Đây là thực thể gốc để quản lý đăng nhập và phân quyền.

```java
User
```

| Thuộc tính | Kiểu dữ liệu  | Mô tả                    |
| ---------- | ------------- | ------------------------ |
| id         | UUID          | Định danh                |
| username   | String        | Tên đăng nhập            |
| password   | String        | Mật khẩu mã hóa          |
| fullName   | String        | Họ tên                   |
| phone      | String        | Số điện thoại            |
| email      | String        | Email                    |
| role       | UserRole      | PATIENT / DOCTOR / ADMIN |
| status     | UserStatus    | ACTIVE / INACTIVE        |
| createdAt  | LocalDateTime | Ngày tạo                 |

---

# 2. Patient (Bệnh nhân)

Mở rộng thông tin riêng của bệnh nhân.

```java
Patient
```

| Thuộc tính       | Kiểu dữ liệu   |
| ---------------- | -------------- |
| id               | UUID           |
| userId           | UUID           |
| dateOfBirth      | LocalDate      |
| gender           | Gender         |
| address          | String         |
| memberCardType   | MemberCardType |
| emergencyContact | String         |

---

# 3. Doctor (Bác sĩ)

```java
Doctor
```

| Thuộc tính        | Kiểu dữ liệu |
| ----------------- | ------------ |
| id                | UUID         |
| userId            | UUID         |
| doctorCode        | String       |
| specialization    | String       |
| qualification     | String       |
| yearsOfExperience | Integer      |
| workingStatus     | DoctorStatus |

---

# 4. MemberCard (Thẻ thành viên)

Vì tương lai có thể thêm nhiều loại thẻ.

```java
MemberCard
```

| Thuộc tính      | Kiểu dữ liệu |
| --------------- | ------------ |
| id              | UUID         |
| cardName        | String       |
| discountPercent | BigDecimal   |
| freeOvertimeFee | Boolean      |
| status          | Boolean      |

Ví dụ:

| cardName | discountPercent | freeOvertimeFee |
| -------- | --------------- | --------------- |
| NORMAL   | 0               | false           |
| GOLD     | 10              | true            |

---

# 5. Appointment (Lịch hẹn khám)

```java
Appointment
```

| Thuộc tính      | Kiểu dữ liệu      |
| --------------- | ----------------- |
| id              | UUID              |
| patientId       | UUID              |
| doctorId        | UUID              |
| appointmentTime | LocalDateTime     |
| visitType       | VisitType         |
| status          | AppointmentStatus |
| note            | String            |

---

# 6. VisitRecord (Phiếu khám)

Khi bệnh nhân thực sự đến khám.

```java
VisitRecord
```

| Thuộc tính    | Kiểu dữ liệu  |
| ------------- | ------------- |
| id            | UUID          |
| appointmentId | UUID          |
| patientId     | UUID          |
| doctorId      | UUID          |
| checkInTime   | LocalDateTime |
| diagnosis     | String        |
| prescription  | String        |
| status        | VisitStatus   |

---

# 7. MedicalService (Dịch vụ khám)

Nghiệp vụ đề bài yêu cầu:

* Khám tổng quát = 200.000
* Khám chuyên khoa = 350.000

```java
MedicalService
```

| Thuộc tính  | Kiểu dữ liệu |
| ----------- | ------------ |
| id          | UUID         |
| serviceCode | String       |
| serviceName | String       |
| basePrice   | BigDecimal   |
| active      | Boolean      |

Dữ liệu mẫu:

| code       | name             | price  |
| ---------- | ---------------- | ------ |
| GENERAL    | Khám tổng quát   | 200000 |
| SPECIALIST | Khám chuyên khoa | 350000 |

---

# 8. QueueTicket (Số thứ tự khám)

Phục vụ chức năng realtime.

```java
QueueTicket
```

| Thuộc tính  | Kiểu dữ liệu  |
| ----------- | ------------- |
| id          | UUID          |
| queueNumber | Integer       |
| patientId   | UUID          |
| doctorId    | UUID          |
| issueTime   | LocalDateTime |
| status      | QueueStatus   |

---

### QueueStatus

```java
WAITING
CALLED
IN_PROGRESS
COMPLETED
CANCELLED
```

---

# 9. Invoice (Hóa đơn)

Kết quả cuối cùng của quá trình tính phí.

```java
Invoice
```

| Thuộc tính     | Kiểu dữ liệu  |
| -------------- | ------------- |
| id             | UUID          |
| patientId      | UUID          |
| visitRecordId  | UUID          |
| subtotal       | BigDecimal    |
| overtimeFee    | BigDecimal    |
| discountAmount | BigDecimal    |
| totalAmount    | BigDecimal    |
| invoiceDate    | LocalDateTime |
| status         | InvoiceStatus |

---

# 10. InvoiceDetail (Chi tiết hóa đơn)

```java
InvoiceDetail
```

| Thuộc tính | Kiểu dữ liệu |
| ---------- | ------------ |
| id         | UUID         |
| invoiceId  | UUID         |
| serviceId  | UUID         |
| quantity   | Integer      |
| unitPrice  | BigDecimal   |
| amount     | BigDecimal   |

---

# 11. Payment (Thanh toán)

Tách riêng để sau này tích hợp VNPay, Momo.

```java
Payment
```

| Thuộc tính      | Kiểu dữ liệu  |
| --------------- | ------------- |
| id              | UUID          |
| invoiceId       | UUID          |
| paymentMethod   | PaymentMethod |
| amount          | BigDecimal    |
| paidAt          | LocalDateTime |
| transactionCode | String        |
| status          | PaymentStatus |

---

# Các Enum quan trọng

### UserRole

```java
PATIENT
DOCTOR
ADMIN
```

### VisitType

```java
GENERAL
SPECIALIST
```

### MemberCardType

```java
NORMAL
GOLD
```

### AppointmentStatus

```java
PENDING
CONFIRMED
CHECKED_IN
COMPLETED
CANCELLED
```

### PaymentMethod

```java
CASH
BANK_TRANSFER
VNPAY
MOMO
```

### nhiệm vụ 3
### prompt
```text
với các thực thể và các thuộc tính quan trọng đã có , bây giừo bạn hãy render cho tôi 1 tấm ảnh sơ đồ ERD bằng PlantUML 
```



#   H N _ K S 2 4 _ C N T T 4 _ D u o n g D u c L o c _ 0 0 2 -  
 