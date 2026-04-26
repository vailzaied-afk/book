import java.util.Objects;

public class Employee {
    private String fullName;
    private int salary;
    private int department;
    private int id;
    private static int idCounter = 1;

    public Employee(String fullName, int salary, int department) {
        this.id = idCounter++;
        this.fullName = fullName;
        this.department = (department >= 1 && department <= 5) ? department : 1;
        this.salary = (salary >= 50 && salary <= 450) ? salary : 50;
    }

    public String getFullName() {
        return fullName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(salary, employee.salary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "fullName='" + fullName + '\'' +
                ", salary=" + salary +
                ", department=" + department +
                ", id=" + id +
                '}';
    }

    public void printShortInfo() {
        System.out.println(fullName + salary);
    }
}
