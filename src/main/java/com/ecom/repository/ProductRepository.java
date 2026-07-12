package com.ecom.repository;

import com.ecom.model.Product;
import com.ecom.utility.ProductUtility;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;
    private final ProductUtility productUtility;

    public ProductRepository(JdbcTemplate jdbcTemplate,
                             ProductUtility productUtility) {
        this.jdbcTemplate = jdbcTemplate;
        this.productUtility = productUtility;
    }

    //Task 1-Insert
    public void save(Product product) {
        String sql = """
                INSERT INTO product
                (name, price, stockQuantity, category_id, vendor_id)
                VALUES (?,?,?,?,?)
                """;
        jdbcTemplate.update(sql,
                product.getName(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getCategory().getId(),
                product.getVendor().getId());
        System.out.println("Product Inserted Successfully...");
    }

    //Task 2-Find Product By Id
    public Product findById(Long id) {
        String sql = """
                SELECT
                    p.id,
                    p.name,
                    p.price,
                    p.stockQuantity,
                    c.id AS category_id,
                    c.name AS category_name,
                    v.id AS vendor_id,
                    v.name AS vendor_name
                FROM product p
                JOIN category c
                ON p.category_id = c.id
                JOIN vendor v
                ON p.vendor_id = v.id
                WHERE p.id = ?
                """;
        return jdbcTemplate.queryForObject(sql, productUtility, id);
    }

    //Task 3-Update Stock
    public void updateStock(Long productId, int newQuantity) {
        String sql = """
                UPDATE product
                SET stockQuantity = ?
                WHERE id = ?
                """;
        jdbcTemplate.update(sql, newQuantity, productId);
        System.out.println("Stock Updated Successfully...");
    }

    //Task 4 -Count Products By Vendor
    public Map<String, Integer> countProductsByVendor() {
        String sql = """
                SELECT
                    v.name,
                    COUNT(p.id) AS product_count
                FROM vendor v
                JOIN product p
                ON v.id = p.vendor_id
                GROUP BY v.name
                """;
        Map<String, Integer> map = new HashMap<>();
        jdbcTemplate.query(sql, rs -> {
            map.put(
                    rs.getString("name"),
                    rs.getInt("product_count")
            );
        });
        return map;
    }
}