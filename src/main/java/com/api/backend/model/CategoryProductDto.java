package com.api.backend.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryProductDto {

    private Long categoryId;
    private String categoryName;
    private List<ProductDto> productDtoList;
}
