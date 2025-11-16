package umc9th.domain.member.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QMember is a Querydsl query type for Member
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMember extends EntityPathBase<Member> {

    private static final long serialVersionUID = -57319025L;

    public static final QMember member = new QMember("member1");

    public final umc9th.global.entity.QBaseEntity _super = new umc9th.global.entity.QBaseEntity(this);

    public final StringPath address = createString("address");

    public final ListPath<umc9th.domain.member.entity.mapping.MemberTerm, umc9th.domain.member.entity.mapping.QMemberTerm> agreedTerms = this.<umc9th.domain.member.entity.mapping.MemberTerm, umc9th.domain.member.entity.mapping.QMemberTerm>createList("agreedTerms", umc9th.domain.member.entity.mapping.MemberTerm.class, umc9th.domain.member.entity.mapping.QMemberTerm.class, PathInits.DIRECT2);

    public final DatePath<java.time.LocalDate> birth = createDate("birth", java.time.LocalDate.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdAt = _super.createdAt;

    public final DateTimePath<java.time.LocalDateTime> deletedAt = createDateTime("deletedAt", java.time.LocalDateTime.class);

    public final StringPath detailAddress = createString("detailAddress");

    public final StringPath email = createString("email");

    public final EnumPath<umc9th.domain.member.enums.Gender> gender = createEnum("gender", umc9th.domain.member.enums.Gender.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final ListPath<umc9th.domain.member.entity.mapping.MemberFood, umc9th.domain.member.entity.mapping.QMemberFood> likedFoods = this.<umc9th.domain.member.entity.mapping.MemberFood, umc9th.domain.member.entity.mapping.QMemberFood>createList("likedFoods", umc9th.domain.member.entity.mapping.MemberFood.class, umc9th.domain.member.entity.mapping.QMemberFood.class, PathInits.DIRECT2);

    public final StringPath name = createString("name");

    public final StringPath phoneNumber = createString("phoneNumber");

    public final NumberPath<Integer> point = createNumber("point", Integer.class);

    public final ListPath<umc9th.domain.review.entity.Reply, umc9th.domain.review.entity.QReply> replies = this.<umc9th.domain.review.entity.Reply, umc9th.domain.review.entity.QReply>createList("replies", umc9th.domain.review.entity.Reply.class, umc9th.domain.review.entity.QReply.class, PathInits.DIRECT2);

    public final ListPath<umc9th.domain.review.entity.Review, umc9th.domain.review.entity.QReview> reviews = this.<umc9th.domain.review.entity.Review, umc9th.domain.review.entity.QReview>createList("reviews", umc9th.domain.review.entity.Review.class, umc9th.domain.review.entity.QReview.class, PathInits.DIRECT2);

    public final StringPath socialId = createString("socialId");

    public final EnumPath<umc9th.global.auth.enums.SocialType> socialType = createEnum("socialType", umc9th.global.auth.enums.SocialType.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updatedAt = _super.updatedAt;

    public QMember(String variable) {
        super(Member.class, forVariable(variable));
    }

    public QMember(Path<? extends Member> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMember(PathMetadata metadata) {
        super(Member.class, metadata);
    }

}

