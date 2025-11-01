package com.example.subastabackend.controller;

import com.example.subastabackend.controller.dto.ProductDto;
import com.example.subastabackend.controller.mapper.ProductMapper;
import com.example.subastabackend.domain.Product;
import com.example.subastabackend.service.ProductService;
import com.example.subastabackend.service.params.ProductUpdateParams;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(value = "*")
@RequestMapping(value = "/api/v1.0/products")
@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> findById (@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }
    @GetMapping("/name-product")
    public ResponseEntity<Product> findByNameProduct (@RequestParam String nameProduct){
        return ResponseEntity.ok(productService.findByNameProduct(nameProduct));
    }

    @PostMapping
    public ResponseEntity<ProductDto> save(@RequestBody ProductDto productDto){
        Product product = productService.save(ProductMapper.map(productDto));
        return new ResponseEntity<>(ProductMapper.map(product),HttpStatus.CREATED);
    }

    //TODO NO_CONTENT request 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Long id){
        productService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct (@PathVariable(name = "id") Long id, @RequestBody ProductUpdateParams productUpdateParams){
        Product product = productService.updateProduct(id, productUpdateParams);
        return ResponseEntity.ok(ProductMapper.map(product));
    }

    @GetMapping
    public ResponseEntity<List<Product>> findAllProducts (@RequestParam(required = false) String keyword, @RequestParam int offset, @RequestParam int limit){
        return ResponseEntity.ok(productService.findAllProducts(keyword, offset, limit));
    }
}
