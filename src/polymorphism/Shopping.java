package polymorphism;

public class Shopping {

	void purchase(int Productid) {
		System.out.println("Product Id : "+Productid);
		System.out.println("----------------------------------------------------------");

	}

	void purchese(int productid, int quantity) {
		System.out.println("Product Id:"+productid);
		System.out.println("product Quantity:"+quantity);
		System.out.println("----------------------------------------------------------");

	}
	void purchase(int productid , int quantity , double discount ) {
		System.out.println("Product Id:"+productid);
		System.out.println("product Quantity:"+quantity);
		System.out.println("Product discount:"+discount);
		System.out.println("----------------------------------------------------------");

		}
	
	void purchase(String productName , int quantity ) {
		
		System.out.println("Product Name:"+productName);
		System.out.println("Product Quantity:"+quantity);
		System.out.println("----------------------------------------------------------");

	}
	public static void main(String[] args) {
		Shopping s1 = new Shopping();
		s1.purchase(1234);
		s1.purchese(1234,5);
		s1.purchase(1234, 5, 10.5);
		s1.purchase("laptop", 5);
		
	}
}

