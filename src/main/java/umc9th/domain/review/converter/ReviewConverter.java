package umc9th.domain.review.converter;

import umc9th.domain.review.dto.ReviewResponseDto;
import umc9th.domain.review.entity.Review;

public class ReviewConverter {

    public static ReviewResponseDto.Create toCreateDto(Review review) {
        return ReviewResponseDto.Create.builder()
                .reviewId(review.getId())
                .storeId(review.getStore().getStoreId())
                .score(review.getScore())
                .content(review.getContent())
                .build();
    }
}
