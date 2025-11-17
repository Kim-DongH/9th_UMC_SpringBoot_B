package umc9th.domain.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umc9th.domain.member.entity.MemberFood;

public interface MemberFoodRepository extends JpaRepository<MemberFood, Long> {
}
