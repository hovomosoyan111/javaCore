package homework.employee;

import java.util.Objects;

public class Employee {
    private String name;
    private String surname;
    private String employeeID;
    private double salary;
    private String company;
    private String position;

    public Employee(String name, String surname, String employeeID, String salary, String company, String position) {
        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        this.salary = Double.parseDouble(salary);
        this.company = company;
        this.position = position;
    }

    public Employee(String id, String name, String company, String surname, double salary, String position) {
        this.employeeID = id;
        this.position = position;
        this.company = company;
        this.salary = salary;
        this.surname = surname;
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeID() {return employeeID;}

    public void setEmployeeID(String setEmployeeID) {
        this.employeeID = employeeID;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Name" + name + " " +
                "\nSurname" + surname + " " +
                "\nEmloyeeID" + employeeID + " " +
                "\nsalary" + salary + " " +
                "\ncompany" + company + " " +
                "\nposition" + position;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Employee)) {
            return false;
        }
        Employee employee = (Employee) obj;
        return this.employeeID.equals(employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(employeeID);
    }
}