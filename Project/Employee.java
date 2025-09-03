public class Employee {
    private int id;
    private String name;
    private String dept;
    private double salary;
    private String email;
    public Employee(int id, String name, String dept, double salary, String email) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.email = email;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDept() {
        return dept;
    }
    public double getSalary() {
        return salary;
    }
    public String getEmail() {
        return email;
    }
    
    public String toString(){
        return id+","+name+","+dept+","+salary+","+email;
    }
}
