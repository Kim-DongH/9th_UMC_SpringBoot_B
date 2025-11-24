package umc9th.global.apiPayload.exception;


import jakarta.validation.ConstraintViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import umc9th.global.apiPayload.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<?> handleConstraintViolation(ConstraintViolationException e) {
        // page 관련 에러코드 하나 정의 하기
        return ApiResponse.onFailure(
                GlobalErrorCode.INVALID_PAGE,
                e.getMessage()
        );
    }

    // 이미 GeneralException, ReviewException 등은 따로 처리
}

