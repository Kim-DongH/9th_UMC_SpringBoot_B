package umc9th.domain.review.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ReviewDto {
    private Long id;
    private String shopName;
    private String address;
    private Double star;
    private LocalDateTime createdAt;
    private String content;
}
