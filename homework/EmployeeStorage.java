package homework;

import java.util.ArrayList;

public class EmployeeStorage {
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee findEmployeeById(String employeeID) {
        for (Employee employee : employees) {
            if (employee.getEmployeeID().equals(employeeID)) {
                return employee;
            }
        }
        return null;
    }

    public ArrayList<Employee> getAllEmployees() {
        return employees;
    }

    public ArrayList<Employee> findEmployeesByCompanyName(String companyName) {
        ArrayList<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getCompany().equals(companyName)) {
                result.add(employee);
            }
        }
        return result;
    }
}
