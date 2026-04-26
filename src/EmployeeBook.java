import java.util.Arrays;

public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public void allEmployees() {


        boolean isEmpty = true;

        for (
                Employee employee : employees) {
            if (employee != null) {

                System.out.println(employee);
                isEmpty = false;
            }
        }

        if (isEmpty) {
            System.out.println("В списке пока нет ни одного сотрудника.");
        }
    }

    @Override
    public String toString() {
        return "EmployeeBook{" +
                "employees=" + Arrays.toString(employees) +
                '}';
    }

    public void averageSalary() {
        double totalSum = 0;
        int count = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                totalSum += employee.getSalary();
                count++;
            }
        }

        if (count > 0) {
            double average = totalSum / count;
            System.out.println("Средняя зарплата: " + average);
        } else {
            System.out.println("Нет данных для расчета средней зарплаты.");
        }
    }

    public void calculateProgressiveTax(Employee employee) {
        double salary = employee.getSalary();
        double taxOnChoice;

        if (salary <= 150000) {
            taxOnChoice = salary * 0.13;
        } else if (salary < 350000) {
            taxOnChoice = salary * 0.17;
        } else {
            taxOnChoice = salary * 0.21;
        }

        System.out.println("Налог для " + employee.getFullName() + ": " + taxOnChoice);
    }

    public void calculateProportionalTax(Employee employee) {
        double salary = employee.getSalary();
        double tax;
        tax = salary * 0.13;


        System.out.println("Налог для " + employee.getFullName() + ": " + tax);
    }

    public void selectTax(String type) {
        for (Employee employee : employees) {
            if (employee != null) {
                switch (type) {
                    case "PROPORTIONAL" -> calculateProportionalTax(employee);
                    case "PROGRESSIVE" -> calculateProgressiveTax(employee);
                    default -> System.out.println("Ошибка: неизвестный тип налога — " + type);
                }
            }
        }
    }

    public void indexWages(int id, int percent) {
        if (percent == 0) {
            System.out.println("Процент равен 0, изменения пропущены.");
            return;
        }

        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            if (employee.getId() != id) {
                continue;
            }

            int currentSalary = employee.getSalary();
            int newSalary = currentSalary + (currentSalary * percent / 100);
            employee.setSalary(newSalary);

            System.out.println("Зарплата обновлена для: " + employee.getFullName());
            return;
        }
    }

    public void searchFirstEmployeeDepartment(int department, int minSalary) {
        boolean found = false;

        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];

            if (employee != null && employee.getDepartment() == department && employee.getSalary() > minSalary) {
                System.out.println("Найден сотрудник в ячейке массива: " + i);
                employee.printShortInfo();
                found = true;
                break;
            }
        }

    }

    public void findMinSalaryWage(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;
        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            index++;
            if (count == employeeNumber) {
                break;
            }
            if (count == 0) {
                System.out.println("Сотрудники с указанными критериями не найдены");
            }
        }
    }

    public boolean identifyEmployee(Employee targetEmployee) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }

        }
        return false;


    }

    public boolean createEmployee(String fullName, int department, int salary) {
        int index = findFreeIndex();
        if (index == -1) {
            System.out.println("Хранилище сотрудников заполнено. Нельзя создать нового");
            return false;
        }
        employees[index] = new Employee(fullName, salary, department);
        return true;
    }

    private int findFreeIndex() {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                return i;
            }

        }
        return -1;
    }


    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }

        }
        return null;


    }


}


