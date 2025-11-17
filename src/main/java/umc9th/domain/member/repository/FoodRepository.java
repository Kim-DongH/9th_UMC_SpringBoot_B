package umc9th.domain.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umc9th.domain.member.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {
}

