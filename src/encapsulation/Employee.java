package encapsulation;

public class Employee {
private int emp_id;
private String name;
private String city;
private String email;
private int age;
private String gender;
private String state;
private String country;
private String department;
private double salary;
private String phone;
private String joining_date;
private String company_name;
private String qualification;


public void setemp_id(int id) {
	this.emp_id=id;
}
public int getemp_id() {
	return emp_id;
}
public void setname(String name) {
	this.name=name;
}
public String getname() {
	return name;
}
public void setcity(String city) {
	this.city=city;
}
public String getcity() {
	return city;
}
public void setemail(String email) {
	this.email=email;
}
public String getemail() {
	return email;
}
public void setage(int age) {
	this.age=age;
}
public int getage() {
	return age;
}
public void setgender(String gender) {
	this.gender=gender;

}
public String getgender() {
	return gender;
	
}
public void setstate(String state) {
	this.state=state;
	}
public String getstate() {
	return state;	
}

public void setcountry(String country) {
	this.country=country;
}
public String getcountry() {
	return country;
}
public void setdepartment(String department) {
	this.department=department;
}
public String getdepartment() {
	return department;
}
public void setsalary(double salary) {
	this.salary=salary;
}
public double getsalary() {
	return salary;
}
public void setphone(String phone) {
	this.phone=phone;
}
public String getphone() {
	return phone;
}
public void setjoiningdate(String joiningdate) {
	this.joining_date = joiningdate;
}
public String getjoiningdate() {
	return joining_date;
}

public void setcompany_name(String company_name) {
	this.company_name=company_name;
}
public String getcompany_name() {
	return company_name;
}

public void setqualification(String qualification) {
	this.qualification=qualification;
}

public String getqualification() {
	return qualification;
}
}
