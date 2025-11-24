package umc9th.domain.store.converter;

import org.springframework.data.domain.Page;
import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.entity.Review;

public class ReviewConverter {

    public static ReviewResDTO.ReviewPreViewListDTO toReviewPreviewListDTO(Page<Review> result) {

        return ReviewResDTO.ReviewPreViewListDTO.builder()
                .reviewList(
                        result.getContent().stream()
                                .map(ReviewConverter::toReviewPreviewDTO)
                                .toList()
                )
                .listSize(result.getSize())
                .totalPage(result.getTotalPages())
                .totalElements(result.getTotalElements())
                .isFirst(result.isFirst())
                .isLast(result.isLast())
                .build();
    }

    public static ReviewResDTO.ReviewPreViewDTO toReviewPreviewDTO(Review review) {

        return ReviewResDTO.ReviewPreViewDTO.builder()
                .ownerNickname(review.getMember().getName())
                .score(review.getStar())
                .body(review.getContent())
                .createdAt(review.getCreatedAt().toLocalDate())
                .build();
    }
}

