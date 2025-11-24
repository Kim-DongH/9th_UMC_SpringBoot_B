package umc9th.domain.store.service;

import umc9th.domain.review.dto.ReviewDto;
import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.dto.ReviewSortKey;

public interface ReviewService {

    // 검색 API
    Page<ReviewDto> search(
            String location,
            Integer starFloor,
            String shopName,
            ReviewSortKey sortKey,
            boolean desc,
            int page,
            int size,
            Long authorId
    );

    // 리뷰 생성 API
    ReviewCreateResponse.Create createReview(Long storeId, ReviewCreateRequest.Create request);

    // 가게 리뷰 목록 조회 API (네가 추가한 것)
    ReviewResDTO.ReviewPreViewListDTO getStoreReviews(Long storeId, Integer page);
}

