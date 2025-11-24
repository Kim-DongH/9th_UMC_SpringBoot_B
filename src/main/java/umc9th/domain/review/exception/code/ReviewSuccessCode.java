package umc9th.domain.review.exception.code;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import umc9th.global.apiPayload.code.BaseSuccessCode;

@Getter
@RequiredArgsConstructor
public enum ReviewSuccessCode implements BaseSuccessCode {

    FOUND(HttpStatus.OK,
            "REVIEW200_1",
            "리뷰 목록 조회에 성공했습니다."),

    CREATED(HttpStatus.CREATED,
            "REVIEW201_1",
            "리뷰가 성공적으로 생성되었습니다."),

    UPDATED(HttpStatus.OK,
            "REVIEW200_2",
            "리뷰가 성공적으로 수정되었습니다."),

    DELETED(HttpStatus.OK,
            "REVIEW200_3",
            "리뷰가 성공적으로 삭제되었습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
