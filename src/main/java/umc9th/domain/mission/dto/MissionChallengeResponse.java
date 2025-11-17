package umc9th.domain.mission.dto;

import lombok.Builder;

public class MissionChallengeResponse {

    @Builder
    public record ChallengeDTO(
            Long memberMissionId,
            Long missionId,
            String missionCondition,
            String storeName,
            String status   // CHALLENGING / SUCCESS / FAIL
    ) {}
}
