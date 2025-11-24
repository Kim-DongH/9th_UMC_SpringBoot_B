package umc9th.domain.review.dto;

import java.util.List;

public record ReviewPreViewDTO (
    List<ReviewResDTO.ReviewPreViewDTO> reviewList,
    Integer listSize,
    Integer totalPage,
    Long totalElements,
    Boolean isFirst,
    Boolean isLast
) {}
