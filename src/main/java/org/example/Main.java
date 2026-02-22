package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Employee> employees = List.of(
                new Employee("Ali Aliyev", "UZB", 20),
                new Employee("George Clif", "US", 22),
                new Employee("Adam Helmet", "UK", 21),
                new Employee("Szi Xuan", "CHINA", 25),
                new Employee("Asliddinxon Komilov", "UZB", 19),
                new Employee("Kim Phu Yun", "KOR", 29),
                new Employee("Hamza", "JOR", 26),
                new Employee("David Cruz", "Can", 25),
                new Employee("Gonzales Pedro", "Bra", 31),
                new Employee("Alex Truman", "US", 27),
                new Employee("Alexis Greedy", "UK", 29),
                new Employee("Bran McMillian", "UK", 23),
                new Employee("Lee Pin", "CHINA", 23)
        );

        List<Employee> findByUZB = filterEmployees(employees, employee -> employee.getCountry()
                .equals("UZB"));
        List<Employee> findByUS = filterEmployees(employees, employee -> employee.getCountry()
                .equals("US"));
        List<Employee> findNumberWhichAgeOld = filterEmployees(employees, employee -> employee
                .getAge() > 25);
        List<Employee> findByNameCharacter = filterEmployees(employees, employee -> employee
                .getFullName().startsWith("B"));
        for (Employee employee : findByUZB) {
            System.out.println(employee);
        }
        for (Employee employee : findByUS) {
            System.out.println(employee);
        }
        for (Employee employee : findNumberWhichAgeOld) {
            System.out.println(employee);
        }
        for (Employee employee : findByNameCharacter) {
            System.out.println(employee);
        }
    }

    public static List<Employee> filterEmployees(List<Employee> employees, Predicate<Employee> predicate) {
        List<Employee> employeeList = new ArrayList<>();
        for (Employee e : employees) {
            if (predicate.test(e)) {
                employeeList.add(e);
            }
        }
        return employeeList;
    }
}
