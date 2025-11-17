package umc9th.global.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import umc9th.domain.member.repository.FoodRepository;
import umc9th.domain.member.exception.FoodException;
import umc9th.domain.member.exception.code.FoodErrorCode;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FoodExistValidator implements ConstraintValidator<ExistFoods, List<Long>> {

    private final FoodRepository foodRepository;

    @Override
    public boolean isValid(List<Long> values, ConstraintValidatorContext context) {

        // null 이나 빈 리스트는 여기서 막지 말고 @NotNull, @Size 같은 걸로 처리하는 게 보통이라 true로 둠
        if (values == null || values.isEmpty()) {
            return true;
        }

        boolean isValid = values.stream()
                .allMatch(id -> foodRepository.existsById(id));

        if (!isValid) {
            // 기본 메시지 제거
            context.disableDefaultConstraintViolation();
            // FoodErrorCode.NOT_FOUND 메시지로 교체
            context.buildConstraintViolationWithTemplate(FoodErrorCode.NOT_FOUND.getMessage())
                    .addConstraintViolation();
        }

        return isValid;
    }
}
