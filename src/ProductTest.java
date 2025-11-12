
public class ProductTest {
	public static void main(String[] args){
		Product p1 = new Product("Laptop", "Electronics", 50);
		
		p1.displayinfo();
		
		p1.setStock(45);
		
		p1.displayinfo();
	}
}
