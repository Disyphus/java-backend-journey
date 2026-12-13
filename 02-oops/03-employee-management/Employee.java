public class Employee {
    
    private String employeeName;
    private int    employeeId;
    private double monthlySalary;


    // setter for name 
    public void setEmployeeName(String name){
        this.employeeName = name;
    }
    public void setMonthlySalary(double salary){
        if(salary <= 0 ){
            return ;
        }

        this.monthlySalary = salary;
    }
    
    // getters 
    public String getEmployeeName(){
        return  this.employeeName;
    }
    public double getEmployeeSalary(){
        return this.monthlySalary;
    }
    public int getEmployeeId(){
        return this.employeeId;
    }

    // constructor 
    public Employee(String name, int id , double salary )
    {
        setMonthlySalary(salary);
        setEmployeeName(name);

        this.employeeId = id;
    }

    public double calculateAnnualSalary(){
        return (getEmployeeSalary() * 12);
    }

    public void displayDetails(){
        System.out.println("Employee Name : " + getEmployeeName());
        System.out.println("Employee Id : " + getEmployeeId());
        System.out.println("Monthly Salary : " + getEmployeeSalary());
        System.err.println("Annual Salary : " + this.calculateAnnualSalary());
    }
}
