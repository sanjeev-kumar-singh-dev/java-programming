package java_interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class EmployeeSecondHighestSalary {

	private String name;
	private double salary;

	public EmployeeSecondHighestSalary() {
	}

	public EmployeeSecondHighestSalary(String name, double salary) {
		this.name = name;
		this.salary = salary;

	}

	public double getSalary() {
		return salary;
	}

	public static void main(String[] args) {
		
		List<EmployeeSecondHighestSalary> emps=Arrays.asList(
				new EmployeeSecondHighestSalary("sanjeev",7000),
				new EmployeeSecondHighestSalary("rahul",15000),
				new EmployeeSecondHighestSalary("hari",5000),
				new EmployeeSecondHighestSalary("kaveri",2000));
		
		Optional<Double>secondHighestSalry=
				emps.stream()
				.map(EmployeeSecondHighestSalary::getSalary)
				.distinct()
				.sorted(Comparator
						.reverseOrder())
				.skip(1).
				findFirst();
		
		System.out.println("The Second highest Salary of the employees is:::->"
		+secondHighestSalry);
		

	}

}
