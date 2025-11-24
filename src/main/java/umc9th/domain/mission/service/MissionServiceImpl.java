package umc9th.domain.mission.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import umc9th.domain.member.entity.Member;
import umc9th.domain.member.exception.MemberException;
import umc9th.domain.member.exception.code.MemberErrorCode;
import umc9th.domain.member.repository.MemberRepository;
import umc9th.domain.mission.entity.Mission;
import umc9th.domain.mission.entity.MissionStatus;
import umc9th.domain.mission.repository.MissionRepository;

@Service
@RequiredArgsConstructor
public class MissionServiceImpl implements MissionService {

    private final MemberRepository memberRepository;
    private final MissionRepository missionRepository;

    @Override
    public MissionResDTO.MissionListDTO getMyInProgressMissions(Long memberId, Integer page) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberException(MemberErrorCode.NOT_FOUND));

        PageRequest pageRequest = PageRequest.of(page - 1, 10);

        Page<Mission> result = missionRepository.findAllByMemberAndStatus(
                member,
                MissionStatus.IN_PROGRESS,
                pageRequest
        );

        return MissionConverter.toMissionListDTO(result);
    }
}

