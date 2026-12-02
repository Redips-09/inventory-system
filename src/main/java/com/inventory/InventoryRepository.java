package com.inventory;
import java.util.HashMap;
import org.springframework.stereotype.Repository;
import com.inventory.exception.DuplicateProductException;
import com.inventory.exception.ProductNotFoundException;


@Repository
public class InventoryRepository{

	private final HashMap<Integer, Product> productMap;

	public InventoryRepository(){
		productMap = new HashMap<>();
}

public void addProduct(Product p){
	if(p == null){throw new IllegalArgumentException("PRODUCT CANNOT BE NULL");}
	if(productMap.containsKey(p.getId())){throw new DuplicateProductException("PRODUCT ID ALREADY EXISTS");}
	productMap.put(p.getId(),p);
}

public Product getProduct(int id){
	if( ! productMap.containsKey(id)){
		throw new ProductNotFoundException("KEY DOES NOT EXIST");
}
	return productMap.get(id);
}

public void removeProduct(int id){
	if(! productMap.containsKey(id)){
		throw new IllegalArgumentException("KEY VALUE PAIR DOESNT EXIST");		
}
	productMap.remove(id);
}

public boolean productExists(int id){
	return productMap.containsKey(id);
}

public int getProductCount(){
	return productMap.size();

}

}
