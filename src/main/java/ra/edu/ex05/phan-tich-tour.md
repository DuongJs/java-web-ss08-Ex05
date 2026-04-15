## 1. Thiết kế Kiến Trúc Và Logic

### 1.1. Bộ công cụ và annotation đang dùng

Để giữ đúng nguyên tắc tách biệt trách nhiệm (Separation of Concerns), hệ thống phối hợp annotation có sẵn ở mức field và annotation tự tạo ở mức class.

| Quy tắc nghiệp vụ | Cấp áp dụng | Annotation | Diễn giải |
| :--- | :--- | :--- | :--- |
| **Mã tour (VN_... hoặc INT_...)** | Field-level | `@Pattern` | Dùng Regex `^(VN|INT)_\d{5}$` để buộc đúng tiền tố và đúng 5 chữ số phía sau. |
| **Giá tiền phải > 0** | Field-level | `@NotNull`, `@Positive` | Ngăn dữ liệu rỗng, số âm hoặc bằng 0. |
| **Giá trẻ em <= Giá người lớn** | Class-level | `@ValidTour` (Custom) | Cần so sánh hai trường nên phải kiểm tra ở cấp object DTO. |
| **Ngày khởi hành >= hôm nay** | Field-level | `@NotNull`, `@FutureOrPresent` | Không cho phép chọn ngày đã qua. |
| **Ngày kết thúc > Ngày khởi hành** | Class-level | `@ValidTour` (Custom) | Gom kiểm tra chéo ngày và giá trong cùng validator để tối ưu xử lý. |

### 1.2. Luồng xử lý dữ liệu (Data Flow)

1. **Người dùng nhập liệu:** Người dùng điền form HTML và nhấn Submit để gửi POST request.
2. **Spring binding dữ liệu:** Spring MVC ánh xạ dữ liệu từ form vào `TourDto` theo đúng kiểu (`String`, `Long`, `LocalDate`).
3. **Kích hoạt validation:** Khi controller nhận tham số `@Valid`, chuỗi kiểm tra bắt đầu.
   - Chạy các rule field-level trước (`@Pattern`, `@Positive`, `@FutureOrPresent`).
   - Chạy rule class-level sau (`@ValidTour`) để kiểm tra tương quan giá và ngày.
4. **Xử lý lỗi:** Nếu có lỗi, Spring đưa lỗi vào `BindingResult` và controller trả lại view `create-tour.html`.
   - Thymeleaf dùng `th:field` để giữ lại dữ liệu đã nhập.
   - Thymeleaf dùng `th:errors` để hiển thị lỗi đúng ngay bên dưới field bị sai.
5. **Thành công:** Nếu `bindingResult.hasErrors()` trả về `false`, luồng tiếp tục xuống tầng service/database.

## 3. Kịch Bản Test Rủi Ro (Test Cases)

Thiết kế hiện tại theo hướng phòng thủ nhiều lớp để tránh lỗi 500 khi nhận dữ liệu không hợp lệ.

### Test Case 1: Gửi request rỗng bằng Postman (bẫy null)
- **Input:** `{}` (thiếu toàn bộ trường).
- **Kết quả mong đợi:** Không phát sinh `NullPointerException` vì validator custom luôn kiểm tra null trước khi so sánh. Các rule `@NotNull` sẽ bắt lỗi và trả phản hồi yêu cầu nhập đủ dữ liệu.

### Test Case 2: Truyền chuỗi sai định dạng cho ngày
- **Input:** `startDate = "hôm nay đẹp trời"`.
- **Kết quả mong đợi:** Spring fail ở bước binding vì `@DateTimeFormat(pattern = "yyyy-MM-dd")` không parse được chuỗi này sang `LocalDate`. Lỗi được đưa vào `BindingResult`, form trả về với thông báo sai định dạng, server vẫn an toàn.

### Test Case 3: Ngày kết thúc ở quá khứ và nhỏ hơn ngày khởi hành
- **Input:** `startDate = 2026-12-01`, `endDate = 2024-01-01`.
- **Kết quả mong đợi:** Rule class-level trong validator custom chặn lại vì điều kiện `endDate.isAfter(startDate)` không thỏa. Lỗi gắn vào field `endDate` để Thymeleaf hiển thị chính xác tại vị trí nhập ngày kết thúc.