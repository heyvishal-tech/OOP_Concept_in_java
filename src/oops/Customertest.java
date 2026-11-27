package oops;



public class Customertest {
public static void main(String[] args) {
	Customer c1 = new Customer();

	c1.setcustomer_id(123);
	c1.setname("Vishal");
	c1.setcity("Pune");
	
	System.out.println(c1.getcustomer_id());
	System.out.println(c1.getname());
	System.out.println(c1.getcity());
	
	
}
}
