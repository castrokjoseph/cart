package com.shopingcart.cart.service;

import com.shopingcart.cart.model.Product;
import com.shopingcart.cart.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

     public List<Product>getAllProducts(){
         return repo.findAll();
     }

    public Optional<Product> getProductsById(int id) {
         return repo.findById(id);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {

         product.setImageName(imageFile.getOriginalFilename());
         product.setImageType(imageFile.getContentType());
         product.setImageData(imageFile.getBytes());
         return repo.save(product);
    }

//    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
//
//        product.setImageName(imageFile.getOriginalFilename());
//        product.setImageType(imageFile.getContentType());
//        product.setImageData(imageFile.getBytes());
//        return repo.save(product);
//    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // update normal fields
        existing.setName(product.getName());
        existing.setDesc(product.getDesc());
        existing.setBrand(product.getBrand());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        existing.setReleaseDate(product.getReleaseDate());
        existing.setAvailable(product.getAvailable());
        existing.setQuantity(product.getQuantity());

        // update image only if new file is uploaded
        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImageName(imageFile.getOriginalFilename());
            existing.setImageType(imageFile.getContentType());
            existing.setImageData(imageFile.getBytes());
        }

        return repo.save(existing);
    }


    public void deleteProduct(int id) {
         repo.deleteById(id);
    }


    public List<Product> searchProducts(String keyword) {
         return repo.searchProducts(keyword);
    }
}
