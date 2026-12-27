package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest //start mini version for testing, allows you not to touch your actual data
@Import(ProductService.class) //testing only loads repository so we need to also import services since that is what we are testing
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) //load the original total/result before the test so we can compare with testing

public class ProductServiceTest {

    @Autowired
    private ProductService productService;

    // assertEquals(expected, actual, "message shown if it fails");
    @Test
    public void search_withNoFilters_shouldReturnAllProducts(){
        // arrange
        int expectedAmount = 12;

        // act
        var noFilterResults = productService.search(null, null, null, null);

        //assert
        assertEquals(expectedAmount, noFilterResults.size(), "searching with no filters, all products should return");
    }

    @Test
    public void update_withNewStock_shouldSaveStock(){
        // arrange
        int productId = 1;
        int expectedStock = 100;
        var stockChange = new Product(0, "Smartphone", new BigDecimal("499.99"), 1, "A powerful smartphone.", "Black", 100, false, "smartphone.jpg");


        // act
        productService.update(productId, stockChange);
        var updatedProduct = productService.getById(productId);

        //assert
        assertEquals(expectedStock, updatedProduct.getStock(), "stock should result in the updated amount after saved");
    }


}
