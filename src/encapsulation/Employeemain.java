package encapsulation;

public class Employeemain {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		
		e1.setemp_id(123);
		e1.setname("vishal");
		e1.setcity("pune");
		e1.setemail("vishal@gmail.com");
		e1.setage(21);
		e1.setgender("male");
		e1.setstate("Maharashtra");
		e1.setcountry("India");
		e1.setdepartment("IT");
		e1.setsalary(400000);
		e1.setphone("9529604636");
		e1.setjoiningdate("01-06-2027");
		e1.setcompany_name("Google");
		e1.setqualification("Bsc.cs");
		
		System.out.println(e1.getemp_id());
		System.out.println(e1.getname());
		System.out.println(e1.getcity());
		System.out.println(e1.getemail());
		System.out.println(e1.getage());
		System.out.println(e1.getgender());
		System.out.println(e1.getstate());
		System.out.println(e1.getcountry());
		System.out.println(e1.getdepartment());
		System.out.println(e1.getsalary());
		System.out.println(e1.getphone());
		System.out.println(e1.getjoiningdate());
		System.out.println(e1.getcompany_name());
		System.out.println(e1.getqualification());
		
		
	}
}
