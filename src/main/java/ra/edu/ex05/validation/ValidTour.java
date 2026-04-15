package ra.edu.ex05.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TourRuleValidator.class)
@Target({ElementType.TYPE}) // Áp dụng ở cấp class để kiểm tra nhiều field cùng lúc
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTour {
    String message() default "Thông tin tour chưa hợp lệ";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}