package umc9th.domain.member.service.command;

import umc9th.domain.member.converter.MemberConverter;
import umc9th.domain.member.dto.req.MemberReqDTO;
import umc9th.domain.member.dto.res.MemberResDTO;
import umc9th.domain.member.entity.Food;
import umc9th.domain.member.entity.Member;
import umc9th.domain.member.entity.mapping.MemberFood;
import umc9th.domain.member.repository.FoodRepository;
import umc9th.domain.member.repository.MemberFoodRepository;
import umc9th.domain.member.repository.MemberRepository;

import java.util.ArrayList;
import java.util.List;

public class MemberCommandServiceImpl implements MemberCommandService{
    private final MemberRepository memberRepository;
    private final MemberFoodRepository memberFoodRepository;
    private final FoodRepository foodRepository;


    @Override
    public MemberResDTO.JoinDTO signup(
            MemberReqDTO.JoinDTO dto
    ){

        // 사용자 생성
        Member member = MemberConverter.toMember(dto);
        // DB 적용
        memberRepository.save(member);

        // 선호 음식 존재 여부 확인
        if (dto.preferCategory().size() > 1){
            List<MemberFood> memberFoodList = new ArrayList<>();

            // 선호 음식 ID별 조회
            for (Long id : dto.preferCategory()){

                // 음식 존재 여부 검증
                Food food = foodRepository.findById(id)
                        .orElseThrow(() -> new FoodException(FoodErrorCode.NOT_FOUND));

                // MemberFood 엔티티 생성 (컨버터 사용해야 함)
                MemberFood memberFood = MemberFood.builder()
                        .member(member)
                        .food(food)
                        .build();

                // 사용자 - 음식 (선호 음식) 추가
                memberFoodList.add(memberFood);
            }

            // 모든 선호 음식 추가: DB 적용
            memberFoodRepository.saveAll(memberFoodList);
        }


        // 응답 DTO 생성
        return MemberConverter.toJoinDTO(member);
    }
}
