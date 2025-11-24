package umc9th.domain.store.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import umc9th.domain.review.converter.ReviewConverter;
import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.entity.Review;
import umc9th.domain.review.repository.ReviewRepository;
import umc9th.domain.store.entity.Store;
import umc9th.domain.store.exception.StoreException;
import umc9th.domain.store.exception.code.StoreErrorCode;
import umc9th.domain.store.repository.StoreRepository;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final StoreRepository storeRepository;
    private final ReviewRepository reviewRepository;

    @Override
    public ReviewResDTO.ReviewPreViewListDTO getStoreReviews(Long storeId, Integer page) {

        // 1. 가게 가져오기 (없으면 예외)
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new StoreException(StoreErrorCode.NOT_FOUND));

        // 2. 페이징 정보 만들기 (프론트는 1부터, JPA는 0부터라서 -1)
        PageRequest pageRequest = PageRequest.of(page - 1, 10);  // 한 페이지에 10개

        // 3. 해당 가게의 리뷰를 페이징해서 조회
        Page<Review> result = reviewRepository.findAllByStore(store, pageRequest);

        // 4. 엔티티 Page<Review> → DTO ReviewPreViewListDTO 로 변환 (Converter 사용)
        return ReviewConverter.toReviewPreviewListDTO(result);
    }
}
