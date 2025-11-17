package umc9th.domain.member.service.command;

import umc9th.domain.member.dto.req.MemberReqDTO;
import umc9th.domain.member.dto.res.MemberResDTO;

public interface MemberCommandService {
    MemberResDTO.JoinDTO signup(
            MemberReqDTO.JoinDTO dto
    );
}
