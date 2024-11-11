package com.wearltnow.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCommentResponse {
    private Long commentId;           // ID của bình luận
    private Long productId;           // ID sản phẩm
    private Long userId;              // ID người dùng
    private String content;            // Nội dung bình luận
    private Integer rate;              // Đánh giá sao (1-5)
    private Long parentId;             // ID bình luận cha (nếu có)
    private LocalDateTime createdAt;

    // Thêm thuộc tính để chứa danh sách bình luận và trung bình đánh giá
    private List<ProductCommentResponse> comments; // Danh sách bình luận
    private Double averageRate; // Trung bình đánh giá

    // Constructor cho trường hợp chỉ có danh sách bình luận và trung bình đánh giá
    public ProductCommentResponse(List<ProductCommentResponse> comments, Double averageRate) {
        this.comments = comments;
        this.averageRate = averageRate;
    }

    public static class Comment {
        private Long commentId;  // ID bình luận
        private String content;  // Nội dung bình luận
        private String username; // Tên người dùng
        private Double rate;     // Đánh giá của người dùng

        // Getter, Setter
    }
}
