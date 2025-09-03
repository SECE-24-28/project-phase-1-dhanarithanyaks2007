import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int empCount = 0;
        int ch;
        Employee[] employees = new Employee[20];
        try{
            FileWriter fw = new FileWriter("employee.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            do{
                System.out.println("\n1.Add Employee");
                System.out.println("2.View Employee");
                System.out.println("3.Exit");
                System.out.print("Enter Choice:");
                ch = sc.nextInt();
                switch(ch){
                    case 1:
                    if(empCount>=employees.length){
                        System.out.println("Cannot add more employees!");
                        break;
                    }
                    System.out.print("Enter Employee ID:");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter Employee Name:");
                    String name = sc.nextLine();
                    System.out.print("Entr Department:");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary:");
                    double salary = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Email:");
                    String email = sc.nextLine();
                    employees[empCount] = new Employee(id, name, dept, salary, email);
                    bw.write(employees[empCount].toString());
                    bw.newLine();
                    empCount++;
                    System.out.println("Employee Added Successfully!");
                    break;

                    case 2:
                    System.out.println("\nEmployee Details");
                    System.out.printf("%-10s%-15s%-15s%-10s%-25s\n","ID","NAME","DEPT","SALARY","EMAIL");
                    for(int i=0;i<empCount;i++){
                        System.out.printf("%-10d%-15s%-15s%-10.2f%-25s\n",employees[i].getId(),employees[i].getName(),employees[i].getDept(),employees[i].getSalary(),employees[i].getEmail());
                    }
                    break;

                    case 3:
                    System.out.println("Exiting.....");
                    break;
                    default:
                    System.out.println("Invalid choice! Try again");
                }

            }while(ch!=3);
            bw.close();
            fw.close();
        }catch (Exception e) {
            System.out.println("Error:"+e.getMessage());
        }
        sc.close();
    }
}
