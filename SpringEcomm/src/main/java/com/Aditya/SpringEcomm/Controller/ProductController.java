package com.Aditya.SpringEcomm.Controller;

import com.Aditya.SpringEcomm.Model.DTO.Product;
import com.Aditya.SpringEcomm.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    public ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> GetAllProduct(){
        return new ResponseEntity<>(service.GetAllProducts(), HttpStatus.ACCEPTED);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> GetProduct(@PathVariable int id){
        Product product = service.getProdcutById(id);
        if(product.getId() > 1)
            return new ResponseEntity<>(product, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
        Product product = service.getProdcutById(productId);
        return new ResponseEntity<>(product.getImageByte(), HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product savedProduct = null;
        try {
            savedProduct = service.addProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("product/{id}")
    public ResponseEntity<String> Update(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product updated_product = null;
        try {
            updated_product = service.updateProduct(product, imageFile);
            return new ResponseEntity<>("updated", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @DeleteMapping("product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product = service.getProdcutById(id);

        if(product != null){
            service.deleteProduct(id);
            return new ResponseEntity<String>("Deleted", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<String>("Not found",  HttpStatus.NOT_FOUND);
        }
    }


    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam("keyword") String keyword){
        List<Product> products = service.searchProducts(keyword);
        System.out.println("searching with "+keyword);
        return new ResponseEntity<List<Product>>(products, HttpStatus.OK);
    }


}
