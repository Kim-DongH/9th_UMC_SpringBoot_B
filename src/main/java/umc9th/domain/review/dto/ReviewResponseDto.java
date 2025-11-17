package umc9th.domain.review.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewResponseDto {

    @Builder
    public record Create(
            Long reviewId,
            String storeName,
            int rating,
            String content,
            LocalDateTime createdAt
    ) {}
}
