package CollectionsDSA;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;
import DSA.Employee;

public class Client {
		public static void main(String[] args) {
			//Employee emp=new Employee();
			HashMap<Integer,Employee> database=new HashMap();
			int empId=100;
			while(true)
			{
				System.out.println("1.add Employee");
				System.out.println("2.Update Employee");
				System.out.println("3.get Employee by Id");
				System.out.println("4.delete employee id");
				System.out.println("5.get all Employees");
				System.out.println("enter your choice:");
				Scanner sc=new Scanner(System.in);
				int option=sc.nextInt();
				switch(option)
				{
				case 1:
					System.out.println("add employee details");
					System.out.println("enter your name:");
					String empName=sc.next();
					System.out.println("enter your salary");
					int empSal=sc.nextInt();
					System.out.println("enter your address");
					String empAdd=sc.next();
					System.out.println("enter your email ");
					String empMail=sc.next();
					Employee emp=new Employee(empName,empSal,empAdd,empMail);
					database.put(+empId, emp);
					System.out.println("employee registration succefull"+"-"+empId);
					break;
				case 2:
					System.out.println("enter employee id to update");
					int eid1=sc.nextInt();
					System.out.println("enter your name:");
					String eName=sc.next();
					System.out.println("enter your salary");
					int eSal=sc.nextInt();
					System.out.println("enter your address");
					String eAdd=sc.next();
					System.out.println("enter your email ");
					String eMail=sc.next();
					Employee emp1=new Employee(eName,eSal,eAdd,eMail);
					database.put(eid1, emp1);
					System.out.println("employee updated scuccesfully"+eid1);
					break;
				case 3:
					System.out.println("enter employee id to get details");
					int eid2=sc.nextInt();
					Employee fetchDetails=database.get(eid2);
					System.out.println(fetchDetails);//to string
					break;
				case 4:
					System.out.println("enter id to delete");
					int empId3=sc.nextInt();
					database.remove(empId3);
					System.out.println("employee is deleted succesfully");
					break;
				case 5:
					Set<Entry<Integer,Employee>> res=database.entrySet();
					Iterator<Entry<Integer,Employee>>itr=res.iterator();
					while(itr.hasNext())
					{
						Entry<Integer,Employee> finalResult=itr.next();
						System.out.println(finalResult.getKey()+" "+finalResult.getValue());
					}
					break;
				default:
					System.out.println("please enter valid input...");
					break;
				}

			}
			
		}

	}


