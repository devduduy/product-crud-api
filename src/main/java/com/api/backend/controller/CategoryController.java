package com.api.backend.controller;

import com.api.backend.model.CategoryDto;
import com.api.backend.model.CategoryProductDto;
import com.api.backend.model.ResponseDto;
import com.api.backend.service.ICategoryService;
import com.api.backend.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private IProductService productService;

    @GetMapping("/{id}/products")
    public ResponseEntity<CategoryProductDto> getProductsByCategory(@PathVariable Long id) {
        CategoryProductDto categoryProductDto = productService.getProductsByCategory(id);

        return ResponseEntity.status(HttpStatus.OK).body(categoryProductDto);
    }

    @PostMapping("/add")
    public ResponseEntity<ResponseDto> insertCategories(@RequestBody CategoryDto categoryDto){
        categoryService.insertCategory(categoryDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto("201", "Berhasil simpan category"));
    }
}
