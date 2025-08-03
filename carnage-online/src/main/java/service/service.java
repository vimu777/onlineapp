package service;

import dao.ProductDAO;
import model.Product;

public class service{ 
	
	private static service instance;
	public ProductDAO productDAO;
	
	private service() {
		
	}
	
	
	public static service getInstance() {
		if(instance==null ) {
			synchronized (service.class){
				if(instance==null) {
					instance=new service();
				}
			}
		}
		return instance;
	}




public void addProduct(Product product) {
	productDAO.addProduct(product);
}

}
