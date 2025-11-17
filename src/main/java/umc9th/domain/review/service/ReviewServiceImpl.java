package umc9th.domain.review.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umc9th.domain.member.entity.Member;
import umc9th.domain.member.entity.MemberRepository;
import umc9th.domain.member.exception.MemberException;
import umc9th.domain.member.code.MemberErrorCode;
import umc9th.domain.review.ReviewConverter;
import umc9th.domain.review.dto.ReviewRequestDto;
import umc9th.domain.review.dto.ReviewResponseDto;
import umc9th.domain.review.entity.Review;
import umc9th.domain.review.repository.ReviewRepository;
import umc9th.domain.store.entity.Store;
import umc9th.domain.store.repository.StoreRepository;
import umc9th.domain.store.exception.StoreException;
import umc9th.domain.store.code.StoreErrorCode;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final StoreRepository storeRepository;
    private final MemberRepository memberRepository;

    // 로그인 대신 하드코딩할 회원 ID
    private static final Long HARD_CODED_MEMBER_ID = 1L;

    @Override
    @Transactional
    public ReviewResponseDto.Create createReview(ReviewRequestDto.Create dto) {

        Store store = storeRepository.findById(dto.storeId())
                .orElseThrow(() -> new StoreException(StoreErrorCode.NOT_FOUND));

        Member member = memberRepository.findById(HARD_CODED_MEMBER_ID)
                .orElseThrow(() -> new MemberException(MemberErrorCode.NOT_FOUND));

        Review review = Review.builder()
                .store(store)
                .member(member)
                .score(dto.score())
                .content(dto.content())
                .build();

        reviewRepository.save(review);

        return ReviewConverter.toCreateDto(review);
    }
}
