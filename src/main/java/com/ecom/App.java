package com.ecom;

import com.ecom.model.Category;
import com.ecom.model.Product;
import com.ecom.model.Vendor;
import com.ecom.service.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        ProductService service = context.getBean(ProductService.class);

        // Existing Category and Vendor (must already exist in DB)
        Category category = new Category();
        category.setId(1);

        Vendor vendor = new Vendor();
        vendor.setId(1);

        // Create Product
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(65000);
        product.setStockQuantity(20);
        product.setCategory(category);
        product.setVendor(vendor);

        // Task 1 - Insert
        service.save(product);

        // Task 2 - Find By Id
        System.out.println(service.findById(1L));

        // Task 3 - Update Stock
        service.updateStock(1L, 50);

        // Task 4 - Count Products By Vendor
        System.out.println(service.countProductsByVendor());

        ((AnnotationConfigApplicationContext) context).close();
    }
}