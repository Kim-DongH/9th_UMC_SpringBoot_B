package umc9th.domain.review.controller;

import com.example.umc9th.domain.review.dto.ReviewDto;
import com.example.umc9th.domain.review.dto.ReviewSortKey;
import com.example.umc9th.domain.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.exception.code.ReviewSuccessCode;
import umc9th.global.apiPayload.ApiResponse;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController implements ReviewControllerDocs{

    private final ReviewService reviewService;

    @GetMapping("/search")
    public Page<ReviewDto> search(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer starFloor,
            @RequestParam(required = false) String shopName,
            @RequestParam(defaultValue = "CREATED_AT") ReviewSortKey sortKey,
            @RequestParam(defaultValue = "true") boolean desc,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long authorId
    ) {
        return reviewService.search(location, starFloor, shopName, sortKey, desc, page, size, authorId);
        // authorId는 “내가 쓴 리뷰만” 옵션이 필요할 때 사용 (없으면 null)
    }

    @PostMapping("/stores/{storeId}")
    public ApiResponse<ReviewCreateResponse.Create> createReview(
            @PathVariable Long storeId,
            @Valid @RequestBody ReviewCreateRequest.Create request
    ) {
        return ApiResponse.onSuccess(
                // 성공 코드 (없으면 GeneralSuccessCode.SUCCESS 같은 걸로 일단 써도 돼)
                umc9th.global.apiPayload.code.GeneralSuccessCode.OK,
                reviewService.createReview(storeId, request)
        );
    }

    // 가게 리뷰 목록 조회 API
    @GetMapping("/stores/{storeId}")
    public ApiResponse<ReviewResDTO.ReviewPreViewListDTO> getStoreReviews(
            @PathVariable Long storeId,
            @RequestParam(defaultValue = "1") Integer page
    ) {
        ReviewSuccessCode code = ReviewSuccessCode.FOUND;
        return ApiResponse.onSuccess(code, reviewService.getStoreReviews(storeId, page));
    }


}
