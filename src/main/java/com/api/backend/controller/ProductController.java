package com.api.backend.controller;

import com.api.backend.model.ProductDto;
import com.api.backend.model.ResponseDto;
import com.api.backend.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProduct(){
        List<ProductDto> productDtos = productService.getAllProduct();

        return ResponseEntity.status(HttpStatus.OK).body(productDtos);
    }

    @PostMapping(value = "/add", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto> insertProduct(@RequestBody ProductDto productDto){
        productService.insertProduct(productDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto("201", "Berhasil simpan product"));
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<ResponseDto> deleteProductById(@PathVariable Long id){
        productService.deleteProductById(id);

        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto("200", "Berhasil hapus product"));
    }

    @GetMapping("/tes")
    public String testApi(){
        return "Api worked!";
    }
}
