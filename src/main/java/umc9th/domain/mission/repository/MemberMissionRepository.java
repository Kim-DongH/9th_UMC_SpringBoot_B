package umc9th.domain.mission.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umc9th.domain.member.entity.Member;
import umc9th.domain.mission.entity.MemberMission;
import umc9th.domain.mission.entity.Mission;

public interface MemberMissionRepository extends JpaRepository<MemberMission, Long> {

    // 같은 회원이 같은 미션에 이미 도전 중인지 체크
    boolean existsByMemberAndMission(Member member, Mission mission);
}
