package entities;

public class Employee extends Person {

    private int salary;
    private String department;

    public Employee(String name, String surname, int age, double height, int salary, String department) {
        super(name, surname, age, height);
        this.salary = salary;
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
