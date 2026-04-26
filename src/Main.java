public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();
        employeeBook.createEmployee("Петров Петр Петрович", 1, 100_000);
        employeeBook.createEmployee("Сергеев Сергей Сергеевич", 2, 450_000);
        employeeBook.createEmployee("Максимов Масим Максимович", 3, 300_000);
        employeeBook.createEmployee("Евгеньев Евгений Евгеньевич", 4, 200_000);
        employeeBook.createEmployee("Иванов Иван Иванович", 5, 50_000);
        employeeBook.createEmployee("Павлов Павел Павлович", 1, 75_000);
        employeeBook.createEmployee("Антонов Антон Антонович", 2, 400_000);
        employeeBook.createEmployee("Петров Антон Петрович", 3, 380_000);
        employeeBook.createEmployee("Петров Петр Антонович", 4, 80_000);
        employeeBook.createEmployee("Иванов Петр Петрович", 5, 120_000);
        employeeBook.createEmployee("Максимов Петр Петрович", 5, 110_000);


        employeeBook.allEmployees();
        employeeBook.averageSalary();

        System.out.println("\n=== 3. Проверка налогов (Пропорциональный) ===");
        employeeBook.selectTax("PROPORTIONAL");

        System.out.println("\n=== 4. Проверка налогов (Прогрессивный) ===");
        employeeBook.selectTax("PROGRESSIVE");

        System.out.println("\n=== 5. Поиск первого в отделе 1 с зарплатой > 150 ===");
        employeeBook.searchFirstEmployeeDepartment(1, 150);

        System.out.println("\n=== 6. Поиск сотрудников с зарплатой ниже 350 (макс. 2 чел) ===");
        employeeBook.findMinSalaryWage(350, 2);

        System.out.println("\n=== 7. Индексация зарплаты по ID (ID 1 +10%) ===");
        employeeBook.indexWages(1, 10);

        System.out.println("\n=== 8. Поиск объекта по ID (ID 2) ===");
        Employee found = employeeBook.getEmployeeById(2);
        if (found != null) {
            found.printShortInfo();
        }

        System.out.println("\n=== 9. Проверка идентификации (по зарплате) ===");
        Employee testEmp = new Employee("Тест", 300, 2);
        boolean exists = employeeBook.identifyEmployee(testEmp);
        System.out.println("Сотрудник с такой зарплатой существует: " + exists);
    }


}
