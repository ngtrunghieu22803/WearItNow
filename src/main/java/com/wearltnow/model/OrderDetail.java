    package com.wearltnow.model;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Builder;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.math.BigDecimal;
    import java.time.LocalDateTime;
        @Entity
        @Table(name = "order_details")
        @Builder
        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public class OrderDetail extends AbstractModel{
            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long orderDetailId;

            private BigDecimal price;

            @ManyToOne
            @JoinColumn(name = "order_id")
            private Order order;

            @ManyToOne
            @JoinColumn(name = "product_id")
            private Product product;

            private String color;
            private String size;
            private int quantity;
        }


