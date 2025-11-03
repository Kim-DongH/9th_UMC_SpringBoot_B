package umc9th.domain.member.entity.mapping;

import umc9th.domain.member.entity.Member;
import umc9th.domain.member.entity.Term;
import umc9th.global.entity.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "member_term",
        indexes = {
                @Index(name="idx_member_term_member", columnList="member_id"),
                @Index(name="idx_member_term_term", columnList="term_id")
        })

public class MemberTerm extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberTermId;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "term_id", nullable = false)
    private Term term;


}
