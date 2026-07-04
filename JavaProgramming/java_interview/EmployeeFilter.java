package java_interview;
import java.util.*;
import java.util.stream.*;

class Employees {
    private int id;
    private String name;
    private int age;
    private int jobGrade;
    private int yearOfJoining;

    public Employees(int id, String name, int age, int jobGrade, int yearOfJoining) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.jobGrade = jobGrade;
        this.yearOfJoining = yearOfJoining;
    }

    public int getAge() {
        return age;
    }

    public int getJobGrade() {
        return jobGrade;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", jobGrade=" + jobGrade +
                ", yearOfJoining=" + yearOfJoining +
                '}';
    }
}

public class EmployeeFilter {

    public static void main(String[] args) {
        // Example list of employees
        List<Employees> employees = Arrays.asList(
                new Employees(1, "Alice", 45, 9, 2021),
                new Employees(2, "Bob", 38, 10, 2019),
                new Employees(3, "Charlie", 50, 8, 2022),
                new Employees(4, "David", 42, 9, 2023),
                new Employees(5, "Eve", 41, 10, 2022)
        );

        // Filter employees based on criteria and limit to 1000 records
        List<Employees> filteredEmployees = employees.stream()
                .filter(e -> e.getAge() > 40)
                .filter(e -> e.getJobGrade() > 8)
                .filter(e -> e.getYearOfJoining() > 2020)
                .limit(1000) // Limit to 1000 records
                .collect(Collectors.toList());

        // Print the filtered employees
        filteredEmployees.forEach(System.out::println);
    }
}
