package DSA;

public class Employee {
	int empid;
	String empname;
	public Employee(int empid,String empname) {
		this.empid=empid;
		this.empname=empname;
	}
	public Employee(String empName2, int empSal, String empAdd, String empMail) {
	}
	public static void main(String[] args) {
		Employee emp1=new Employee(121,"devaseena");
		Employee emp2=new Employee(122,"deva");
		Employee emp3=new Employee(123,"seena");
        Employee emp4=new Employee(124,"raja");
        Employee emp[]= {emp1,emp2,emp3,emp4};
        for(Employee ee:emp) {
        	System.out.println(ee);
        }
		
	}

}
