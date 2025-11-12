
public class Product {
	private String name;
	private String category;
	private int stock;
	
	public Product(String name, String category, int stock){
		setName(name);
		setCategory(category);
		setStock(stock);
	}
	
	public void displayinfo(){
		System.out.println("Name: " + name);
		System.out.println("Category: " + category);
		System.out.println("Stock: " + stock);
	}
	
	public void setName(String newName){
		this.name = newName;
	}
	
	public void setCategory(String newCategory){
		this.category = newCategory;
	}
	
	public void setStock(int newStock){
		if(newStock >= 0)
			this.stock = newStock;
		else
			System.err.println("Error: Stock must be 0 or positive value.");
	}
	
	public String getName(){
		return name;
	}
	public String getCategory(){
		return category;
	}
	public int getStock(){
		return stock;
	}
	
	
}
