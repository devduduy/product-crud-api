package com.api.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

//    @JsonIgnore
    private Long id;

    private String name;
    private Double price;
    private int stock;
    private LocalDateTime createdAt;
    private Long categoryId;
}
