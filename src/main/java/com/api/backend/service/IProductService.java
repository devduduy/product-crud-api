package com.api.backend.service;

import com.api.backend.entity.Product;
import com.api.backend.model.CategoryProductDto;
import com.api.backend.model.ProductDto;
import com.api.backend.model.ResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IProductService {

    List<ProductDto> getAllProduct();

    CategoryProductDto getProductsByCategory(Long categoryId);

    void insertProduct(ProductDto productDto);

    void deleteProductById(Long id);

}
