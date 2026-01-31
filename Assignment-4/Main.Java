import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
            new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
            new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
            new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
            new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
            new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );

        // Task 1: Filter – Salary > 60000
        List<Employee> highSalaryEmployees =
                employees.stream()
                        .filter(e -> e.salary > 60000)
                        .toList();

        // Task 2: Map – Extract employee names
        List<String> employeeNames =
                employees.stream()
                        .map(e -> e.name)
                        .toList();

         // Task 3: Distinct – Unique employee names
        Set<String> uniqueNames =
                employees.stream()
                        .map(e -> e.name)
                        .collect(Collectors.toSet());

         // Task 4: Sorting – Salary descending
      List<Employee> task4 =
                employees.stream()
                        .sorted((Employee e1, Employee e2) ->
                                Integer.compare(e2.salary, e1.salary))
                        .collect(Collectors.toList());

         // Task 5: Group By – Department wise employees
        Map<String, List<Employee>> employeesByDept =
                employees.stream()
                        .collect(Collectors.groupingBy(e -> e.dept));

         // Task 6: Max – Highest paid employee
        Optional<Employee> highestPaidEmployee =
                employees.stream()
                        .max(Comparator.comparingInt(e -> e.salary));

        // Task 7: Average – Average salary
        double averageSalary =
                employees.stream()
                        .mapToInt(e -> e.salary)
                        .average()
                        .orElse(0);

        // Task 8: Count – Number of employees per department
        Map<String, Long> employeeCountByDept =
                employees.stream()
                        .collect(Collectors.groupingBy(e -> e.dept, Collectors.counting()));

        // Task 9: AnyMatch – Any employee with Java skill?
        boolean hasJavaSkill =
                employees.stream()
                        .anyMatch(e -> e.skills.contains("Java"));

        // Task 10: FlatMap – All unique skills
        Set<String> allSkills =
                employees.stream()
                        .flatMap(e -> e.skills.stream())
                        .collect(Collectors.toSet());

        // Task 11: Find First – First IT employee
        Optional<Employee> firstITEmployee =
                employees.stream()
                        .filter(e -> e.dept.equals("IT"))
                        .findFirst();

        // Task 12: Reduce – Total salary expense
        int totalSalary =
                employees.stream()
                        .map(e -> e.salary)
                        .reduce(0, Integer::sum);

        // OUTPUT (Optional – for verification)
        System.out.println("Task 1: " + highSalaryEmployees);
        System.out.println("Task 2: " + employeeNames);
        System.out.println("Task 3: " + uniqueNames);
        System.out.println("Task 4: " + task4);
        System.out.println("Task 5: " + employeesByDept);
        System.out.println("Task 6: " + highestPaidEmployee.orElse(null));
        System.out.println("Task 7: " + averageSalary);
        System.out.println("Task 8: " + employeeCountByDept);
        System.out.println("Task 9: " + hasJavaSkill);
        System.out.println("Task 10: " + allSkills);
        System.out.println("Task 11: " + firstITEmployee.orElse(null));
        System.out.println("Task 12: " + totalSalary);
    }
}
