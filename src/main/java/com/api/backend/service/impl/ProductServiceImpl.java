package com.api.backend.service.impl;

import com.api.backend.entity.Category;
import com.api.backend.entity.Product;
import com.api.backend.model.CategoryProductDto;
import com.api.backend.model.ProductDto;
import com.api.backend.repository.CategoryRepository;
import com.api.backend.repository.ProductRepository;
import com.api.backend.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDto> getAllProduct() {

        List<ProductDto> productDtos= new ArrayList<>();
        List<Product> products = productRepository.findAll();

        for (Product product : products) {
            ProductDto productDto = productDtoMapper(product);

            productDtos.add(productDto);
        }

        return productDtos;
    }

    @Override
    public CategoryProductDto getProductsByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category tidak ditemukan!"));
//                new ResponseStatusException(HttpStatus.NOT_FOUND, "Category tidak ditemukan!"));

        CategoryProductDto categoryProductDto = new CategoryProductDto();
        List<ProductDto> productDtos= new ArrayList<>();
        List<Product> products = productRepository.findAllByCategoryId(categoryId);

        for (Product product : products) {
            ProductDto productDto = productDtoMapper(product);

            productDtos.add(productDto);
        }

        categoryProductDto.setCategoryId(category.getId());
        categoryProductDto.setCategoryName(category.getName());
        categoryProductDto.setProductDtoList(productDtos);

        return categoryProductDto;
    }

    @Override
    public void insertProduct(ProductDto productDto) {

        Product product = new Product();
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setStock(productDto.getStock());
        product.setCreatedAt(LocalDateTime.now());
        product.setCategoryId(productDto.getCategoryId());

        if(productDto.getId() != null && productDto.getId() > 0){
            product.setId(productDto.getId());
        }

        productRepository.save(product);
    }

    @Override
    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }

    public ProductDto productDtoMapper(Product product){
            ProductDto productDto = new ProductDto();

            productDto.setId(product.getId());
            productDto.setName(product.getName());
            productDto.setPrice(product.getPrice());
            productDto.setStock(product.getStock());
            productDto.setCreatedAt(product.getCreatedAt());
            productDto.setCategoryId(product.getCategoryId());

            return productDto;
    }
}
