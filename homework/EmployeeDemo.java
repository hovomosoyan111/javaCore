package homework;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeDemo {

    public static void main(String[] args) {

        EmployeeStorage employeeStorage = new EmployeeStorage();
        Scanner scanner = new Scanner(System.in);

        int choice = -1;
        while (choice != 0) {
            System.out.println("Please input 0 for EXIT");
            System.out.println("Please input 1 for ADD EMPLOYEE");
            System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
            System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
            System.out.println("Please input 4 for SEARCH EMPLOYEE BY COMPANY NAME");
            choice = scanner.nextInt();
            switch (choice) {
                case 0:
                    System.out.println("Programe finished.");
                    break;
                case 1: {
                    System.out.println("Enter employee ID:");
                    String id = scanner.nextLine();
                    System.out.println("Enter employee name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter company:");
                    String company = scanner.nextLine();
                    System.out.println("Enter employee surname:");
                    String surname = scanner.nextLine();
                    System.out.println("Enter employee salary:");
                    String salary = scanner.nextLine();
                    System.out.println("Enter employee position:");
                    String position = scanner.nextLine();


                    Employee employee = new Employee(id, name, company, surname, salary, position);
                    employeeStorage.addEmployee(employee);
                    System.out.println("Employee added succesfully");

                    break;
            }
                case 2: {
                    ArrayList<Employee> employees = employeeStorage.getAllEmployees();
                    for (Employee employee : employees) {
                        System.out.println(employee);
                    }

                    break;
                }
                case 3: {
                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();
                    Employee employee = employeeStorage.findEmployeeById(employeeID);
                    if (employee != null) {
                        System.out.println(employee);
                    } else {
                        System.out.println("Employee nit found");

                    }

                    break;
                }
                case 4: {
                    System.out.println("Please input company name:");
                    String companyName = scanner.nextLine();
                    ArrayList<Employee> employees = employeeStorage.findEmployeesByCompanyName(companyName);
                    if (employees.isEmpty()) {
                        System.out.println("Employee not found:");
                    } else {

                        for (Employee employee : employees) {
                            System.out.println(employee);
                        }
                    }
                    break;
                }
                default:
                    System.out.println("Invalid input");


            }
        }
    }
}
