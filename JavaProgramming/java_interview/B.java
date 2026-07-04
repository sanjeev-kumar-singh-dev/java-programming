package java_interview;

//interview question in altimetric by
//Ajit kumar singh
class B extends A {

	int b = 30;

	void m2() {

		System.out.println("B-m2");

	}

	void m3() {
		System.out.println("B-m3");
	}

	public static void main(String[] args) {

		A b1 = new B();
		A ao = new B();

		ao.m1();
		ao.m2();
	   // ao.m3(); //The method m3() is undefined for the type A

		System.out.println(b1.b);

	}
}