// com.example.umc9th.domain.review.repository.ReviewQueryRepository
package umc9th.domain.review.repository;

import com.example.umc9th.domain.review.dto.ReviewDto;
import com.example.umc9th.domain.review.dto.ReviewSortKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReviewQueryRepository {

    /**
     * 동적 검색: 위치(주소 일부), 별점대, 가게명/가게ID, 작성자ID 등을 조합
     */
    Page<ReviewDto> search(
            String location,           // 주소 키워드 (nullable)
            Integer starFloor,         // 5/4/3 점대 (nullable)
            Long storeId,              // 가게 ID (nullable)
            String storeName,          // 가게명 (nullable)
            Long memberId,             // 작성자 ID (nullable)
            ReviewSortKey sortKey,     // CREATED_AT / STAR / STORE_NAME
            boolean desc,              // 정렬 방향
            Pageable pageable
    );
}
