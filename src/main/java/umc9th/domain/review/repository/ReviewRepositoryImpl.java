package umc9th.domain.review.repository;

import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import umc9th.domain.review.dto.ReviewResponseDto;
import umc9th.domain.review.dto.ReviewSearchCondition;
import umc9th.domain.review.entity.QReview;
import umc9th.domain.review.entity.Review;
import umc9th.domain.store.entity.QStore;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ReviewRepositoryImpl implements ReviewQueryDsl {

    private final JPAQueryFactory queryFactory;

    @Override
    public List<Review> searchReview(Predicate predicate) {
        QReview review = QReview.review;
        QStore store = QStore.store;
        return queryFactory.selectFrom(review)
                .leftJoin(review.store, store).fetchJoin()
                .where(predicate)
                .fetch();
    }

    @Override
    public List<ReviewResponseDto> searchMemberReviews(Long memberId, ReviewSearchCondition condition) {
        QReview review = QReview.review;
        QStore store = QStore.store;

        var builder = review.member.id.eq(memberId);
        if (condition.getStoreId() != null) builder = builder.and(store.storeId.eq(condition.getStoreId())); // Store PK가 storeId면 store.storeId 로 변경
        if (condition.getRating() != null)   builder = builder.and(review.rating.eq(condition.getRating()));

        return queryFactory
                .select(Projections.constructor(
                        ReviewResponseDto.class,
                        review.reviewId,
                        store.storeId,
                        review.rating,
                        review.content,
                        review.createdAt
                ))
                .from(review)
                .leftJoin(review.store, store)
                .where(builder)
                .fetch();
    }
}
