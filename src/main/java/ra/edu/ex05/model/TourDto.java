package ra.edu.ex05.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import ra.edu.ex05.validation.ValidTour;

import java.time.LocalDate;

@ValidTour // Kích hoạt kiểm tra nghiệp vụ chéo giữa các trường
public class TourDto {

    @NotBlank(message = "Vui lòng nhập mã tour")
    @Pattern(regexp = "^(VN|INT)_\\d{5}$", message = "Mã tour phải có dạng VN_ hoặc INT_ kèm đúng 5 chữ số")
    private String tourCode;

    @NotNull(message = "Vui lòng nhập giá người lớn")
    @Positive(message = "Giá phải lớn hơn 0")
    private Long adultPrice;

    @NotNull(message = "Vui lòng nhập giá trẻ em")
    @Positive(message = "Giá phải lớn hơn 0")
    private Long childPrice;

    @NotNull(message = "Vui lòng chọn ngày khởi hành")
    @FutureOrPresent(message = "Ngày khởi hành phải là hôm nay hoặc sau hôm nay")
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Khớp định dạng ngày từ biểu mẫu HTML
    private LocalDate startDate;

    @NotNull(message = "Vui lòng chọn ngày kết thúc")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Long getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Long adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Long getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Long childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}