package constructors_java;

class Student{
	String name;
	String qualification;
	int age;
	
	Student(){
		System.out.println("This is constructor");
	}
	void Study() {
		System.out.println("Student is learning");
	}
	void Eat() {
		System.out.println("Salim is eating");
	}
	void Sleep() {
		System.out.println("Salim is sleeping");
	}
}

public class Student_Application {

	public static void main(String[] args) {
		
		Student sam = new Student();
		sam.Study();
		sam.Eat();
		sam.Sleep();

	}

}
