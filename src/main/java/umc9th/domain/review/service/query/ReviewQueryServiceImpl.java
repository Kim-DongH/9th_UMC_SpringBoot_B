package umc9th.domain.review.service.query;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import umc9th.domain.review.dto.ReviewResDTO;

@Service
@RequiredArgsConstructor
public class ReviewQueryServiceImpl implements ReviewQueryService{
    @Override
    public ReviewResDTO.ReviewPreViewListDTO findReview(
            String filter,
            String type
    ) {
        return null; // 일단 골격만
    }
}
