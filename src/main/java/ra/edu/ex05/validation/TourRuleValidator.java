package ra.edu.ex05.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ra.edu.ex05.model.TourDto;

public class TourRuleValidator implements ConstraintValidator<ValidTour, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto == null) return true;

        boolean validState = true;

        // 1. Kiểm tra tương quan giá giữa người lớn và trẻ em
        if (dto.getAdultPrice() != null && dto.getChildPrice() != null) {
            if (dto.getChildPrice() > dto.getAdultPrice()) {
                // Bỏ message mặc định để gắn message cụ thể vào field vi phạm
                context.disableDefaultConstraintViolation();
                // Gắn lỗi trực tiếp vào childPrice để hiển thị đúng dưới ô nhập liệu
                context.buildConstraintViolationWithTemplate("Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn")
                        .addPropertyNode("childPrice")
                        .addConstraintViolation();
                validState = false;
            }
        }

        // 2. Kiểm tra thứ tự thời gian của chuyến đi
        if (dto.getStartDate() != null && dto.getEndDate() != null) {
            if (!dto.getEndDate().isAfter(dto.getStartDate())) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Ngày kết thúc phải muộn hơn ngày khởi hành")
                        .addPropertyNode("endDate")
                        .addConstraintViolation();
                validState = false;
            }
        }

        return validState;
    }
}