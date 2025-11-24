package umc9th.domain.mission.service;

import umc9th.domain.mission.dto.MissionResDTO;
import umc9th.domain.mission.entity.Mission;

@Override
public MissionResDTO.MissionDetailDTO completeMission(Long memberId, Long missionId) {

    Mission mission = missionRepository.findById(missionId)
            .orElseThrow(() -> new MissionException(MissionErrorCode.NOT_FOUND));

    // (선택) 본인 미션인지 검증
    if (!mission.getMember().getId().equals(memberId)) {
        throw new MissionException(MissionErrorCode.FORBIDDEN);
    }

    mission.complete();  // 상태를 IN_PROGRESS -> COMPLETED 로 바꾸는 도메인 메서드

    // JPA 영속성 컨텍스트 덕분에 save() 없이도 변경감지 가능

    return MissionConverter.toMissionDetailDTO(mission);
}
