package com.shopingcart.cart.controller;

import com.shopingcart.cart.model.Product;
import com.shopingcart.cart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;
    
    @RequestMapping("/products")
    public ResponseEntity< List<Product>>getAllProducts(){
        return new ResponseEntity<>( service.getAllProducts(), HttpStatus.OK);

    }
    @RequestMapping("/products/{id}")
    public ResponseEntity<Optional<Product> >getProduct(@PathVariable int id){

        Optional<Product> product = service.getProductsById(id);
        if(product.isPresent()) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }
    @PostMapping("/products")
    public ResponseEntity<?>addProduct(@RequestPart Product product,
                                       @RequestPart MultipartFile imageFile){
        try{
            Product product1 = service.addProduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
//    @PutMapping("/products/{id}")
//    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestPart Product product,
//                                           @RequestPart MultipartFile imageFile){
//        try{
//            Product product1 = service.updateProduct(id,product, imageFile);
//            return new ResponseEntity<>("Upated", HttpStatus.CREATED);
//        } catch (Exception e){
//            return new ResponseEntity<>("Failed to Update",HttpStatus.BAD_REQUEST);
//        }
//    }
@PutMapping("/products/{id}")
public ResponseEntity<?> updateProduct(
        @PathVariable int id,
        @RequestPart("product") Product product,
        @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {
    try {
        Product product1 = service.updateProduct(id, product, imageFile);
        return new ResponseEntity<>(product1, HttpStatus.OK);
    } catch (Exception e) {
        return new ResponseEntity<>("Failed to Update: " + e.getMessage(), HttpStatus.BAD_REQUEST);
    }
}


    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id ){
        Optional<Product> product = service.getProductsById(id);
        if(product.isPresent()){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Product Not Found", HttpStatus.NOT_FOUND);
        }

    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        System.out.println(keyword);
        return ResponseEntity.ok(service.searchProducts(keyword));
    }


}

    
