package umc9th.domain.member.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import umc9th.domain.member.dto.req.MemberReqDTO;
import umc9th.domain.member.dto.res.MemberResDTO;
import umc9th.domain.member.exception.code.MemberSuccessCode;
import umc9th.domain.member.service.command.MemberCommandService;
import umc9th.domain.member.service.query.MemberQueryService;
import umc9th.global.apiPayload.ApiResponse;
@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberCommandService memberCommandService;
    private final MemberQueryService memberQueryService;

    // 회원가입
    @PostMapping("/sign-up")
    public ApiResponse<MemberResDTO.JoinDTO> signUp(
            @RequestBody @Valid MemberReqDTO.JoinDTO dto
    ){
        return ApiResponse.onSuccess(MemberSuccessCode.FOUND, memberCommandService.signup(dto));
    }

    // 로그인
    @PostMapping("/login")
    public ApiResponse<MemberResDTO.LoginDTO> login(
            @RequestBody @Valid MemberReqDTO.LoginDTO dto
    ){
        ApiResponse<T> tApiResponse = ApiResponse.onSuccess(MemberSuccessCode.FOUND, memberQueryService.login(dto));
        return tApiResponse;
    }
}
