package umc9th.domain.review.query;

import com.querydsl.core.types.dsl.BooleanExpression;
import org.springframework.util.StringUtils;

import static com.example.umc9th.domain.review.entity.QReview.review;
import static com.example.umc9th.domain.store.entity.QShop.shop;

public final class ReviewPredicates {
    private ReviewPredicates(){}

    public static BooleanExpression byLocation(String keyword){
        return StringUtils.hasText(keyword) ? review.address.containsIgnoreCase(keyword) : null;
    }

    // 4 -> [4.0, 4.999...], 5 -> [5.0, 5.0]
    public static BooleanExpression byStarBand(Integer floor){
        if (floor == null) return null;
        double start = floor;
        double end = (floor >= 5) ? 5.0 : floor + 0.9999;
        return review.star.between(start, end);
    }

    public static BooleanExpression byShopName(String name){
        return StringUtils.hasText(name) ? shop.name.eq(name) : null;
    }

    // (선택) 내 리뷰만 보고 싶을 때
    public static BooleanExpression byAuthorId(Long authorId){
        return (authorId == null) ? null : review.author.id.eq(authorId);
    }
}
