package com.app.ecom.service;

import com.app.ecom.DTO.ProductRequest;
import com.app.ecom.DTO.ProductResponse;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    public ProductResponse saveProduct(ProductRequest productRequest) {
        Product product = new Product();
       product = updateProductRequestToProduct(product,productRequest);
       Product savedProduct = productRepository.save(product);
        return mapToProductResponse(savedProduct);

    }

    private ProductResponse mapToProductResponse(Product savedProduct) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(savedProduct.getId());
        productResponse.setName(savedProduct.getName());
        productResponse.setDescription(savedProduct.getDescription());
        productResponse.setPrice(savedProduct.getPrice());
        productResponse.setStockQuantity(savedProduct.getStockQuantity());
        productResponse.setImageUrl(savedProduct.getImageUrl());
        productResponse.setActive(savedProduct.getActive());
        productResponse.setCategory(savedProduct.getCategory());
        return productResponse;
    }

    private Product updateProductRequestToProduct(Product product, ProductRequest productRequest) {
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setCategory(productRequest.getCategory());
        product.setImageUrl(productRequest.getImageUrl());
        return  product;
    }

    public Optional<ProductResponse> updateProduct(Long id,ProductRequest productRequest) {
        return productRepository.findById(id).map(
                existingProduct->{
                    updateProductRequestToProduct(existingProduct,productRequest);
                    Product savedProduct =productRepository.save(existingProduct);
                    return mapToProductResponse(savedProduct);
                }
                );
    }

    public List<ProductResponse> getProduct() {
        return productRepository.findByActiveTrue().stream()
                .map(this::mapToProductResponse).collect(Collectors.toList());
    }

    public Boolean deleteProduct(Long id) {
          return productRepository.findById(id)
                  .map(product -> {
                      product.setActive(false);
                      productRepository.save(product);
                      return true;
                  }).orElse(false);
    }

    public List<ProductResponse> searchProduct(String keyword) {
        return productRepository.searchProduct(keyword).stream()
                .map(product -> mapToProductResponse(product)).collect(Collectors.toList());
    }
}
