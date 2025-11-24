package umc9th.domain.mission.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import umc9th.domain.mission.dto.MissionChallengeResponse;
import umc9th.domain.mission.dto.MissionResDTO;
import umc9th.domain.mission.service.MissionCommandService;
import umc9th.global.apiPayload.ApiResponse;
import umc9th.global.apiPayload.code.successType.MissionSuccessCode;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/missions")
public class MissionController implements MissionControllerDocs{

    private final MissionCommandService missionCommandService;

    // 4번) 가게의 미션 도전하기 API
    @PostMapping("/{missionId}/challenge")
    public ApiResponse<MissionChallengeResponse.ChallengeDTO> challengeMission(
            @PathVariable Long missionId
    ) {
        return ApiResponse.onSuccess(
                MissionSuccessCode.CHALLENGED,           // 성공 코드
                missionCommandService.challengeMission(missionId)
        );
    }

    @PatchMapping("/{missionId}/complete")
    public ApiResponse<MissionResDTO.MissionDetailDTO> completeMission(
            @RequestParam Long memberId,
            @PathVariable Long missionId
    ) {
        return ApiResponse.onSuccess(
                MissionSuccessCode.UPDATED,
                missionService.completeMission(memberId, missionId)
        );
    }

}
