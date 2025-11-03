package umc9th.domain.review.query;

import com.example.umc9th.domain.review.dto.ReviewSortKey;
import com.querydsl.core.types.dsl.ComparableExpressionBase;

import static com.example.umc9th.domain.review.entity.QReview.review;
import static com.example.umc9th.domain.store.entity.QShop.shop;

public final class ReviewSorts {
    private ReviewSorts(){}

    public static ComparableExpressionBase<?> toExpr(ReviewSortKey key){
        return switch (key) {
            case STAR      -> review.star;
            case SHOP_NAME -> shop.name;
            default        -> review.createdAt;
        };
    }
}
