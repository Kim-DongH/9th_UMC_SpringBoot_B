package umc9th.domain.member.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QFood is a Querydsl query type for Food
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFood extends EntityPathBase<Food> {

    private static final long serialVersionUID = 1782979731L;

    public static final QFood food = new QFood("food");

    public final umc9th.global.entity.QBaseEntity _super = new umc9th.global.entity.QBaseEntity(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdAt = _super.createdAt;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final ListPath<umc9th.domain.member.entity.mapping.MemberFood, umc9th.domain.member.entity.mapping.QMemberFood> likedBy = this.<umc9th.domain.member.entity.mapping.MemberFood, umc9th.domain.member.entity.mapping.QMemberFood>createList("likedBy", umc9th.domain.member.entity.mapping.MemberFood.class, umc9th.domain.member.entity.mapping.QMemberFood.class, PathInits.DIRECT2);

    public final EnumPath<umc9th.domain.member.enums.FoodName> name = createEnum("name", umc9th.domain.member.enums.FoodName.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updatedAt = _super.updatedAt;

    public QFood(String variable) {
        super(Food.class, forVariable(variable));
    }

    public QFood(Path<? extends Food> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFood(PathMetadata metadata) {
        super(Food.class, metadata);
    }

}

