public class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;
public Employee(){}
public Employee(int id,double salary)
{
    this.id= id;
    //this.name=name;
    this.salary=salary;

}
public Employee(String name,String dept,double salary)
{
    //this.id= id;
    this.name=name;
    this.department=dept;
    this.salary=salary;

}
public Employee (int id,String name,double salary,String department)
{
    this.id=id;
    this.department=department;
    this.name=name;
    this.salary=salary;
}
public int getid()
{
    return id;
}
public void setid(int id)
{
    this.id=id;
}
public String getname(){
    return name;
}
public void setname(String name)
{
    this.name=name;
}
public double getsalary()
{
    return salary;

}
public void setsalary(double salary)
{
    this.salary=salary;

}
public String getdepartment()
{
    return department;
}

} 
