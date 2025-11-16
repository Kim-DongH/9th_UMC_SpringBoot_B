package umc9th.domain.test.exception;

import umc9th.global.apiPayload.code.BaseErrorCode;
import umc9th.global.apiPayload.exception.GeneralException;

public class TestException extends GeneralException {
    public TestException(BaseErrorCode code) {
        super(code);
    }
}

