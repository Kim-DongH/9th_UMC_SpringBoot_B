package umc9th.domain.test.dto.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

public class TestResDTO {

    @Getter
    @Builder
    public static class Testing {
        private Long id;
        private String testString;
    }

    @Getter
    @Builder
    public static class Exception {
        private String testString;
    }
}
