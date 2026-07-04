package java_interview;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmpTest {

	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<>();
		empList.add(new Employee(101, "kumar", 1234, "Active", 2000));
		empList.add(new Employee(121, "raju", 4321, "Active", 9000));

		empList.add(new Employee(123, "kumar", 6789, "Active", 4000));

		empList.add(new Employee(321, "kumar", 9876, "inActive", 3000));
		empList.add(new Employee(543, "hari", 6547, "Active", 44440));
		empList.add(new Employee(101, "raja", 1234, "Active", 2000));

		empList.add(new Employee(221, "rani", 2345, "inActive", 97654));
		empList.add(new Employee(435, "kishan", 5432, "Active", 21212100));

		// print emp details based on the department
		Map<Integer, List<Employee>> employeeList = empList.stream()
				.collect((Collectors.groupingBy(Employee::getDeptId)));

		employeeList.entrySet().forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));
		// System.out.println(employeeList);
		System.out.println(
				"+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

		Map<Integer, Long> empCountDept = empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId, Collectors.counting()));
		System.out.println("Count the employee in each department is:::" + empCountDept);

		// show the inactive and inactive employee
		long inactive = empList.stream().filter(e -> "inactive".equals(e.getStatus())).count();
		System.out.println("inactive account of employee:::" + inactive);

		// show the active and inactive employee
		long active = empList.stream().filter(e -> "active".equals(e.getStatus())).count();
		System.out.println("active account of employee:::" + active);

		// Getting the max salary from the employee
		Optional<Employee> emp1 = empList.stream().max(Comparator.comparing(Employee::getSalary));
		System.out.println("Max salary of the employee:::" + emp1);
	}

}
