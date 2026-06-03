package com.semicore.jparel.controllers;

import com.semicore.jparel.entities.Product;
import com.semicore.jparel.services.ProductService;
import com.semicore.jparel.utils.PropsUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProducutsController {

    @Autowired
    private ProductService productService;

    @Autowired
    private PropsUtil propsUtil;
    /*@Value("${scecom.app.name}") // Injecting application name from properties file
    // using SPEL - Spring Expression Language
    private String applicationName;

    @Value("${scecom.app.version}") // Injecting application version from properties file
    private String applicationVersion;
    @Value("${scecom.app.description}") // Injecting application description from properties file
    private String applicationDescription;
    @Value("${scecom.message}") // Injecting a custom message from properties file
    private String message;*/

    @GetMapping("/props")
    public String props(){
        productService.printAppInfo();
       /* return "<h1>" + applicationName + "</h1>" +
                "<h2>Version: " + applicationVersion + "</h2>" +
                "<p>" + applicationDescription + "</p>" +
                "<p>Message: " + message + "</p>";*/
        return "<h1>" + propsUtil.getApplicationName() + "</h1>" +
                "<h2>Version: " + propsUtil.getApplicationVersion() + "</h2>" +
                "<p>" + propsUtil.getApplicationDescription() + "</p>" +
                "<p>Message: " + propsUtil.getMessage() + "</p>";
    }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        // Logic to retrieve all products from the database
        return productService.getAllProducts();
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        // Logic to add a new product to the database
        return productService.addProduct(product);
    }

    public ProductService getProductService() {
        return productService;
    }
/*
    public void setProductService(ProductService productService) {
        this.productService = productService;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getApplicationVersion() {
        return applicationVersion;
    }

    public void setApplicationVersion(String applicationVersion) {
        this.applicationVersion = applicationVersion;
    }

    public String getApplicationDescription() {
        return applicationDescription;
    }

    public void setApplicationDescription(String applicationDescription) {
        this.applicationDescription = applicationDescription;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }*/
}
