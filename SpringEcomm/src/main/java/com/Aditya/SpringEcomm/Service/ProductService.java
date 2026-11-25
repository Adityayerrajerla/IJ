package com.Aditya.SpringEcomm.Service;

import com.Aditya.SpringEcomm.Model.DTO.Product;
import com.Aditya.SpringEcomm.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    public ProductRepo repo;

    public List<Product> GetAllProducts(){
        return repo.findAll();
    }

    public Product getProdcutById(int id) {
        return repo.findById(id).orElse(new Product(-1));
    }

    public Product addProduct(Product product, MultipartFile image) throws Exception{
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageByte(image.getBytes());
        return repo.save(product);
    }

    public Product updateProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageByte(imageFile.getBytes());
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}

