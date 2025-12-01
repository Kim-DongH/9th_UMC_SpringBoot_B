package umc9th.domain.member.dto.res;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import umc9th.domain.member.enums.Gender;
import umc9th.domain.store.enums.Address;
import umc9th.global.annotation.ExistFoods;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class MemberReqDTO {

    public record JoinDTO(
            @NotBlank
            String name,
            @Email
            String email, // 추가된 속성
            @NotBlank
            String password, // 추가된 속성
            @NotNull
            Gender gender,
            @NotNull
            LocalDate birth,
            @NotNull
            Address address,
            @NotNull
            String specAddress,
            @ExistFoods
            List<Long> preferCategory
    ){}

    @Builder
    public record LoginDTO(
            Long memberId,
            String accessToken
    ){}
}
