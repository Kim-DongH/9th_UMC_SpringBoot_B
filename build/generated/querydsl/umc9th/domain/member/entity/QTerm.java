package umc9th.domain.member.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QTerm is a Querydsl query type for Term
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTerm extends EntityPathBase<Term> {

    private static final long serialVersionUID = 1783387297L;

    public static final QTerm term = new QTerm("term");

    public final umc9th.global.entity.QBaseEntity _super = new umc9th.global.entity.QBaseEntity(this);

    public final ListPath<umc9th.domain.member.entity.mapping.MemberTerm, umc9th.domain.member.entity.mapping.QMemberTerm> agreedBy = this.<umc9th.domain.member.entity.mapping.MemberTerm, umc9th.domain.member.entity.mapping.QMemberTerm>createList("agreedBy", umc9th.domain.member.entity.mapping.MemberTerm.class, umc9th.domain.member.entity.mapping.QMemberTerm.class, PathInits.DIRECT2);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdAt = _super.createdAt;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final EnumPath<umc9th.domain.member.enums.TermName> name = createEnum("name", umc9th.domain.member.enums.TermName.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updatedAt = _super.updatedAt;

    public QTerm(String variable) {
        super(Term.class, forVariable(variable));
    }

    public QTerm(Path<? extends Term> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTerm(PathMetadata metadata) {
        super(Term.class, metadata);
    }

}

