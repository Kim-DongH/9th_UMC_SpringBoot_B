package umc9th.domain.review.service.query;

import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.entity.Review;

import java.util.List;

public interface ReviewQueryService {
    // 검색 API
    List<Review> searchReview(
            String filter,
            String type
    ) throws Exception;

    ReviewResDTO.ReviewPreViewListDTO findReview(
            String filter,
            String type
    );
}
