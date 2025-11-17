package umc9th.domain.mission.exception.code;

@Getter
@AllArgsConstructor
public enum MissionSuccessCode implements BaseSuccessCode {

    CHALLENGED(HttpStatus.OK, "MISSION200_1", "미션 도전을 시작했습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
