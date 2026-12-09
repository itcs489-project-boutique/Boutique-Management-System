package com.boutique.service;
 
import com.boutique.enums.ProductCategory;
import com.boutique.model.Product;
import com.boutique.util.DataStore;
import com.boutique.util.Result;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
import static org.junit.jupiter.api.Assertions.*;
 
class ProductLastModifiedTest {
 
    private ProductService productService;
 
    @BeforeEach
    void setUp() {
        DataStore.getInstance().reset();
        productService = new ProductService();
    }
 
    @Test
    void newProduct_hasLastModifiedSet() {
        Result<Product> added = productService.addProduct(
                "Silk Scarf", ProductCategory.ACCESSORY, "", 12.5, 4);
        assertTrue(added.isSuccess());
        assertNotNull(added.getValue().getLastModified());
    }
 
    @Test
    void updateProduct_setsLastModified() {
        Product product = productService.addProduct(
                "Silk Scarf", ProductCategory.ACCESSORY, "", 12.5, 4).getValue();
 
        Result<Product> updated = productService.updateProduct(
                product.getProductId(), "Silk Scarf", ProductCategory.ACCESSORY,
                "Updated description", 15.0, 4);
 
        assertTrue(updated.isSuccess());
        assertNotNull(updated.getValue().getLastModified());
    }
}
