package com.inventory;
import com.inventory.exception.DuplicateProductException;
import com.inventory.exception.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class InventoryRepositoryTest {

    private InventoryRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InventoryRepository();
    }

    @Test
    void emptyRepositoryHasZeroProducts() {
        assertEquals(0, repository.getProductCount());
    }

    @Test
    void addProductTest(){
      Product t = new Product(1,1,"test-product",1.00);
      repository.addProduct(t);
      assertEquals(1, repository.getProductCount());
    }

    @Test
    void retrievalTest(){
	Product t = new Product(1,1,"test-product",1.00);
        repository.addProduct(t);
	assertSame(t,repository.getProduct(1));
    }

   @Test
    void existenceTest(){
	Product t = new Product(1,1,"test-product",1.00);
	repository.addProduct(t);
	assertTrue(repository.productExists(1));
    }

    @Test
     void removalTest(){
	 Product t = new Product(1,1,"test-product",1.00);
	repository.addProduct(t);
	repository.removeProduct(1);
	assertEquals(0, repository.getProductCount());
     }
    
    @Test
     void duplicateProductTest(){
   	Product t = new Product(1,1,"test-product",1.00);
	repository.addProduct(t);
	assertThrows(
      		DuplicateProductException.class, () -> repository.addProduct(t)
        );
     }

     @Test
      void nullProductTest(){
	assertThrows(IllegalArgumentException.class, () -> repository.addProduct(null));

     }

     @Test
      void badRetrievalTest(){
	assertThrows(
		ProductNotFoundException.class, () -> repository.getProduct(3)
	);
      }

}
