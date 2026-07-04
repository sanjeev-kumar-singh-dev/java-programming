package java_interview;

public class BaseClass extends Abc{
	
	BaseClass(){
		super();
	//	this();  //Constructor call must be the first statement in a constructor
		System.out.println("Base class object is created..");
	}
	public static void main(String[] args) {
		BaseClass bs=new BaseClass();
	}

}
