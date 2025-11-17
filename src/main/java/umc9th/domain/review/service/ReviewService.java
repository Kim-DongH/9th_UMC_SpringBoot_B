package umc9th.domain.review.service;

import com.example.umc9th.domain.review.dto.ReviewDto;
import com.example.umc9th.domain.review.dto.ReviewSortKey;
import umc9th.domain.review.dto.ReviewRequestDto;
import umc9th.domain.review.dto.ReviewResponseDto;
import umc9th.domain.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public Page<ReviewDto> search(String location, Integer starFloor, String shopName,
                                  ReviewSortKey sortKey, boolean desc,
                                  int page, int size, Long authorId) {

        List<ReviewDto> content =
                reviewRepository.search(location, starFloor, shopName, sortKey, desc, page, size, authorId);

        long total =
                reviewRepository.countForSearch(location, starFloor, shopName, authorId);

        return new PageImpl<>(content, PageRequest.of(page, size), total);
    }

    public interface ReviewService {

        ReviewResponseDto.Create createReview(ReviewRequestDto.Create dto);
    }
}
