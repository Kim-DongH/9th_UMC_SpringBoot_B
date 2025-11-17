package umc9th.domain.member.exception;

import umc9th.global.apiPayload.code.BaseErrorCode;
import umc9th.global.apiPayload.exception.GeneralException;

public class FoodException extends GeneralException {

    public FoodException(BaseErrorCode code) {
        super(code);
    }
}
