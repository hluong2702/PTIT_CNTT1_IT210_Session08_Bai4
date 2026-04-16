package com.edu.bai4_1;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordMatchValidator.class)
@Documented
public @interface PasswordMatch {
    String message() default "Mật khẩu xác nhận không khớp!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
