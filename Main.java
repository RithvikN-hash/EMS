import java.util.*;
import java.sql.*;
public class Main
{
    public static void main(String[ ] args){
        Scanner sc= new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        while(true){
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
         int choice = sc.nextInt();
         sc.nextLine(); // Consume newline
         switch(choice)
         {
            case 1: 
            
            System.out.println("Enter Employee Details:");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("Salary: ");
            double sal = sc.nextDouble();
            dao.addemployee(new Employee(name,dept,sal));
            break;
            case 2 : 
            List <Employee> list = dao.getAllEmployees();
            for (Employee e :list){
                System.out.println("ID : " + e.getid());
                System.out.println("Name : " + e.getname());
                System.out.println("Department : " + e.getdepartment());
                System.out.println("Salary : "+ e.getsalary());
            }
            break;
            case 3 :
            System.out.println("Enter the ID of the employee to update his salary : ");
            int id = sc.nextInt();
            System.out.println("Enter the new salary for the employee : ");
            double newsalary = sc.nextDouble();
            dao.updateEmployee(new Employee(id,newsalary));
            break;
            case 4 :
            System.out.println("Enter the id of the employee to delete : ");
            int id1 = sc.nextInt();
            dao.deleteEmployee(id1);
            break;
            case 5 : 
            System.exit(0);
            default : 
            System.out.println("Invalid choice! Please try again.");
            
         }  
        }
    }
}