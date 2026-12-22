package DSA;

public class Methods {
//instance method wo rt wo p
	public void displayEmployeeDetails() {
		System.out.println("Employee name is Pooja");
		System.out.println("Employee address:MVP");
		System.out.println("Employee salary is:20000");

	}
	//instance method wo rt with p
	public void display(int empid,String empname) {
		System.out.println("Employee id:"+empid);
		System.out.println("Employee name :"+empname);
	}
	public double displayAnnualSalary(int salary) {
		return salary*12;
	}
	public static void main(String []args) {
		//obJect creation
		Methods emp=new Methods(); 
		emp.displayEmployeeDetails();
		System.out.println("..............");
		emp.display(123,"Pooja");
		System.out.println(".........");
		System.out.println("Annual Salary:"+emp.displayAnnualSalary(20000));
		
		
	}
}
