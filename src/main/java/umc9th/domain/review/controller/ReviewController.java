package umc9th.domain.review.controller;

import com.example.umc9th.domain.review.dto.ReviewDto;
import com.example.umc9th.domain.review.dto.ReviewSortKey;
import com.example.umc9th.domain.review.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {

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
}
