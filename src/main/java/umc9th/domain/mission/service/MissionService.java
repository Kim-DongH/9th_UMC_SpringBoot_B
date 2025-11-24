package umc9th.domain.mission.service;

public interface MissionService {

    MissionResDTO.MissionListDTO getMyInProgressMissions(Long memberId, Integer page);
}
