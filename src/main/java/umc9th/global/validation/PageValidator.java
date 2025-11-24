package umc9th.global.validation;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PageValidator implements ConstraintValidator<ValidPage, Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) return true; // null은 @RequestParam(defaultValue)에서 막음
        return value >= 1;              // 1 이상만 허용
    }
}

