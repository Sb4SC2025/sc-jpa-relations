package com.semicore.jparel.services.impl;

import com.semicore.jparel.entities.ProdSpec;
import com.semicore.jparel.entities.Product;
import com.semicore.jparel.repositories.ProductRepository;
import com.semicore.jparel.services.ProductService;
import com.semicore.jparel.utils.PropsUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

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

    @Override
    public void printAppInfo() {

      /*  System.out.println("Application Name: " + applicationName);
        System.out.println("Version: " + applicationVersion);
        System.out.println("Description: " + applicationDescription);
        System.out.println("Message: " + message);*/
        System.out.println("Application Name: " + propsUtil.getApplicationName());
        System.out.println("Version: " + propsUtil.getApplicationVersion());
        System.out.println("Description: " + propsUtil.getApplicationDescription());
        System.out.println("Message: " + propsUtil.getMessage());
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addProduct(Product product) {
        List<ProdSpec> specs = product.getSpecs();
        if (specs != null) {
            for (ProdSpec spec : specs) {
                spec.setProduct(product);
            }
        }
        return productRepository.save(product);
    }
}
