package homework.employee;

public class EmployeeStorage {
    private Employee[] employees = new Employee[0];

    public void addEmployee(Employee employee) {
        Employee[] newEmployees = new Employee[employees.length + 1];
        for (int i = 0; i < employees.length; i++) {
            newEmployees[i] = employees[i];
        }

    }

    public Employee findEmployeeById(String employeeID) {
        for (Employee employee : employees) {
            if (employee.getEmployeeID().equals(employeeID)) {
                return employee;
            }
        }
        return null;
    }

    public Employee[] getAllEmployees() {
        return employees;
    }

    public Employee[] findEmployeesByCompanyName(String companyName) {
        int count = 0;
        for (Employee employee : employees) {
            if (employee.getCompany().equals(companyName)) {
                count++;
            }
            Employee[] result = new Employee[count];
            int index = 0;
            for (Employee emp : employees) {
                if (emp.getCompany().equals(companyName)) {
                    result[index++] = emp;
                }
            }

            return result;
        }
        return new Employee[0];
    }
}
