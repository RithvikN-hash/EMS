import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public void addemployee(Employee emp)
    {
        String sql = "INSERT INTO employee(name,department,salary) VALUES (?,?,?)";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
            {
                ps.setString(1,emp.getname());
                ps.setString(2,emp.getdepartment());
                ps.setDouble(3,emp.getsalary());
                ps.executeUpdate();
                System.out.println("Employee Added!");

            }
            catch(Exception e)
            {
                e.printStackTrace();
            }

    }
    public List<Employee> getAllEmployees(){
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        try(Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                Employee emp = new Employee(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("salary"),
                rs.getString("department")
               
                );
                list.add(emp);
            }

        }
        catch(Exception e){
            e.printStackTrace();

        }
return list;

    }

    public void updateEmployee(Employee emp){
        String sql = " UPDATE employee SET salary = ? WHERE id = ?";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setDouble(1,emp.getsalary());
            ps.setInt(2,emp.getid());
            ps.executeUpdate();
            System.out.println("Employee Updated!");
        }
        catch(Exception e){
            e.printStackTrace();

        }
    }
        public void deleteEmployee(int id){
            String sql = "DELETE FROM employee WHERE id=?";
            try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1,id);
                ps.executeUpdate();
                System.out.println("Employee Deleted!");
            }
            catch(Exception e){
                e.printStackTrace();
            }
            }
        
    }
