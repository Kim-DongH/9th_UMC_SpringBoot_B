package umc9th.domain.mission.service;

import umc9th.domain.mission.dto.MissionChallengeResponse;

public interface MissionCommandService {

    // 미션 도전 시작
    MissionChallengeResponse.ChallengeDTO challengeMission(Long missionId);
}
