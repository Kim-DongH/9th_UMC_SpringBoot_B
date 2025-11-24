package umc9th.domain.mission.converter;

import org.springframework.data.domain.Page;
import umc9th.domain.mission.dto.MissionResDTO;
import umc9th.domain.mission.entity.Mission;

public class MissionConverter {

    public static MissionResDTO.MissionListDTO toMissionListDTO(Page<Mission> result) {

        return MissionResDTO.MissionListDTO.builder()
                .missions(
                        result.getContent().stream()
                                .map(MissionConverter::toMissionPreviewDTO)
                                .toList()
                )
                .listSize(result.getSize())
                .totalPage(result.getTotalPages())
                .totalElements(result.getTotalElements())
                .isFirst(result.isFirst())
                .isLast(result.isLast())
                .build();
    }

    public static MissionResDTO.MissionPreviewDTO toMissionPreviewDTO(Mission mission) {

        return MissionResDTO.MissionPreviewDTO.builder()
                .missionId(mission.getId())
                .storeName(mission.getStore().getName())
                .title(mission.getTitle())
                .status(mission.getStatus().name())
                .build();
    }
}
