package CollectionsDSA;

// Custom Exception
class InvalidEmployeeException extends Exception {
    public InvalidEmployeeException(String message) {
        super(message);
    }
}

public class Employee {

    private String empName;
    private int empSal;
    private String empAdd;
    private String empMail;

    // Getters and Setters
    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) throws InvalidEmployeeException {
        if (empName == null || empName.trim().isEmpty()) {
            throw new InvalidEmployeeException("Employee name cannot be empty");
        }
        this.empName = empName;
    }

    public int getEmpSal() {
        return empSal;
    }

    public void setEmpSal(int empSal) throws InvalidEmployeeException {
        if (empSal <= 0) {
            throw new InvalidEmployeeException("Salary must be greater than zero");
        }
        this.empSal = empSal;
    }

    public String getEmpAdd() {
        return empAdd;
    }

    public void setEmpAdd(String empAdd) throws InvalidEmployeeException {
        if (empAdd == null || empAdd.trim().isEmpty()) {
            throw new InvalidEmployeeException("Address cannot be empty");
        }
        this.empAdd = empAdd;
    }

    public String getEmpMail() {
        return empMail;
    }

    public void setEmpMail(String empMail) throws InvalidEmployeeException {
        if (empMail == null || !empMail.contains("@")) {
            throw new InvalidEmployeeException("Invalid email address");
        }
        this.empMail = empMail;
    }

    // Default Constructor
    public Employee() {
    }

    // Parameterized Constructor
    public Employee(String empName, int empSal, String empAdd, String empMail)
            throws InvalidEmployeeException {

        setEmpName(empName);
        setEmpSal(empSal);
        setEmpAdd(empAdd);
        setEmpMail(empMail);
    }

    @Override
    public String toString() {
        return "Employee [empName=" + empName
                + ", empSal=" + empSal
                + ", empAdd=" + empAdd
                + ", empMail=" + empMail + "]";
    }
    // Main Method
    public static void main(String[] args) {

        try {
            Employee e = new Employee(
                    "Ram",
                    25000,
                    "Hyderabad",
                    "ram@gmail.com"
            );

            System.out.println(e);

        } catch (InvalidEmployeeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}