package umc9th.domain.review.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import umc9th.domain.review.dto.ReviewDto;
import umc9th.domain.review.dto.ReviewSortKey;
import umc9th.domain.review.dto.ReviewResDTO;
import umc9th.domain.review.exception.code.ReviewSuccessCode;
import umc9th.global.apiPayload.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

public interface ReviewControllerDocs {

    // 🔎 리뷰 검색 API Doc
    @Operation(
            summary = "리뷰 검색 API",
            description = "조건(location, starFloor, shopName 등)에 맞는 리뷰를 검색합니다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "검색 성공")
    })
    Page<ReviewDto> search(
            String location,
            Integer starFloor,
            String shopName,
            ReviewSortKey sortKey,
            boolean desc,
            int page,
            int size,
            Long authorId
    );


    // ✍ 리뷰 생성 API Doc
    @Operation(
            summary = "리뷰 생성 API",
            description = "특정 가게에 리뷰를 등록합니다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "리뷰 생성 성공"),
            @ApiResponse(responseCode = "404", description = "가게를 찾을 수 없음")
    })
    ApiResponse<?> createReview(
            Long storeId,
            Object request
    );


    // 📝 가게 리뷰 목록 조회 API Doc
    @Operation(
            summary = "가게 리뷰 목록 조회 API",
            description = "특정 가게의 리뷰 목록을 페이지네이션으로 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "404", description = "가게 또는 리뷰 없음")
    })
    ApiResponse<ReviewResDTO.ReviewPreViewListDTO> getStoreReviews(
            Long storeId,
            Integer page
    );
}

