package java_interview;

public class Doctor {
	
	private int doctorId;
	private String doctorName;
	private int deptId;
	private String status="Active";
	private int salary;
	
	
	
	public Doctor(int doctorId, String doctorName, int deptId, String status, int salary) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.deptId = deptId;
		this.status = status;
		this.salary = salary;
	}



	public int getDoctorId() {
		return doctorId;
	}



	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}



	public String getDoctorName() {
		return doctorName;
	}



	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}



	public int getDeptId() {
		return deptId;
	}



	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public int getSalary() {
		return salary;
	}



	public void setSalary(int salary) {
		this.salary = salary;
	}



	@Override
	public String toString() {
		return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName + ", deptId=" + deptId + ", status="
				+ status + ", salary=" + salary + "]";
	}






	

}
