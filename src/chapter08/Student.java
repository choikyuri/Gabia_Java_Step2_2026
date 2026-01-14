package chapter08;

public class Student extends People{ //People() X
	
	public int studentNo;
	
	public Student(String name, String phone, int studentNo) {
		//super();//People() X
		super(name, phone); //People(String name, String ssn)
		this.studentNo=studentNo;
	}

}
