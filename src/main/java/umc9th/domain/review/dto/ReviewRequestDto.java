package umc9th.domain.review.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ReviewRequestDto {

    public record Create(
            @NotNull(message = "가게 ID는 필수입니다.")
            Long storeId,

            @NotNull(message = "평점은 필수입니다.")
            @Min(value = 1, message = "평점은 1 이상이어야 합니다.")
            @Max(value = 5, message = "평점은 5 이하이어야 합니다.")
            Integer score,

            @NotBlank(message = "리뷰 내용은 비어 있을 수 없습니다.")
            String content
    ) {}
}