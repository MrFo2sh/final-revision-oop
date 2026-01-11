import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Employee implements Comparable<Employee> {
    int employeeID;
    String employeeName;
    double salary;

    public Employee(int employeeID, String employeeName, double salary) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee emp2) {
        if (this.salary > emp2.salary)
            return 1;
        else if (this.salary < emp2.salary)
            return -1;
        return 0;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeID=" + employeeID +
                ", employeeName='" + employeeName + '\'' +
                ", salary=" + salary +
                "}\n";
    }

    public static void main(String[] args) {
        ArrayList<Employee> employeeList = new ArrayList<>();
        try {
            Scanner sc = new Scanner(new File("employees.txt"));
            String fullData = sc.nextLine();

            String[] employeesStr = fullData.split(",");

            for (String emp : employeesStr) {
                String[] empData = emp.trim().split(" ");

                int id = Integer.parseInt(empData[0]);
                String name = empData[1];
                double salary = Double.parseDouble(empData[2]);

                employeeList.add(new Employee(id, name, salary));
            }

            Collections.sort(employeeList);

            System.out.println(employeeList);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
