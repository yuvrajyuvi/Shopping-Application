package com.app.ecom.controller;

import com.app.ecom.DTO.ProductRequest;
import com.app.ecom.DTO.ProductResponse;
import com.app.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/product")
    public ResponseEntity<ProductResponse> saveProduct(@RequestBody ProductRequest productRequest){
        ProductResponse productResponse = productService.saveProduct(productRequest);
        return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,@RequestBody ProductRequest productRequest){
        return productService.updateProduct(id,productRequest).map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());

    }

    @GetMapping("/product")
    public ResponseEntity<List<ProductResponse>> getProduct(){
        return new ResponseEntity<List<ProductResponse>>(productService.getProduct(),HttpStatus.OK);
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<Boolean> deleteProduct(@PathVariable Long id) {
        Boolean delete = productService.deleteProduct(id);
        return delete ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/product/search")
    public ResponseEntity<List<ProductResponse>> getProductByName(@RequestParam String keyword){
        return new ResponseEntity<>(productService.searchProduct(keyword),HttpStatus.FOUND);
    }
}
