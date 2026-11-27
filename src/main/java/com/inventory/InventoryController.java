package com.inventory;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(InventoryRepository repository) {
        this.repository = repository;
    }

@GetMapping("/count")
	public int getCount(){
	return repository.getProductCount();
        }

@PostMapping
public Product addProduct(@RequestBody Product product) {

	repository.addProduct(product);
	return product;
}

@GetMapping("/{id}")
public Product getProduct(@PathVariable("id") int id){

	return repository.getProduct(id);

}

@GetMapping("/{id}/exists")
public boolean productExists(@PathVariable("id") int id){

	return repository.productExists(id);

}

@DeleteMapping("/{id}")
public void deleteProduct(@PathVariable("id") int id){

	repository.removeProduct(id);

}





}
