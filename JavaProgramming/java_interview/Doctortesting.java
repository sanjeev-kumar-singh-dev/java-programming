package java_interview;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class Doctortesting {
	public static void main(String[] args) {
		List<Doctor> dlist=new ArrayList();
		dlist.add(new Doctor(101, "Mathew", 1001, "active", 10000));
		dlist.add(new Doctor(102, "John", 1002, "active", 40000));
		dlist.add(new Doctor(103, "Peter", 1003, "inactive", 60000));
		dlist.add(new Doctor(104, "Bala", 1003, "active", 10000));
		dlist.add(new Doctor(105, "Kamal", 1004, "active", 90000));
		
		// Print doctor details based on the department
		Map<Integer,List<Doctor>> dldept=dlist
				.stream()
				.collect(
						Collectors
						.groupingBy(
								Doctor::getDeptId));
		//System.out.println(dldept);
		dldept
		.entrySet()
		.forEach(entry->{
			System.out.println(entry.getKey()+"---------"+entry.getValue());
		});
		
		
		////2. cont the doctor department
		Map<Integer,Long> dcountDept=dlist.stream().collect(Collectors.groupingBy(Doctor::getDeptId,Collectors.counting()));
		
		System.out.println(dcountDept);
		
	//check whether doctor service is active or deactive	
	long activeacct=	dlist.stream().filter(d->"active".equals(d.getStatus())).count();
		System.out.println("active account status:::"+activeacct);
		
	//check whether doctor service is inactive	
	long inactiveacct=	dlist.stream().filter(d->"inactive".equals(d.getStatus())).count();
		System.out.println("inactive account status:::----"+inactiveacct);
		
		//maximum and minimum salary of the doctor
		Optional<Doctor> doc1=dlist.stream().max(Comparator.comparing(Doctor::getSalary));
		
		Optional<Doctor> doc2=dlist.stream().min(Comparator.comparing(Doctor::getSalary));
          System.out.println("Maximum salary of the doctor is:::"+doc1);
          System.out.println("Minimum salary of the doctor is:::"+doc2);
       
          //find the top salary of the doctor from the doctor department
          
          Map<Integer,Optional<Doctor>> topsalDoctorDeptwise=dlist.stream().collect(Collectors.groupingBy(Doctor::getDeptId,Collectors.reducing(BinaryOperator.maxBy(Comparator.comparing(Doctor::getSalary)))));
          
          topsalDoctorDeptwise.entrySet().forEach(entry->{
        	  System.out.println("dept   "+entry.getKey()+"  top doctor  "+entry.getValue());
        	  
          });
          

	}
	

}
