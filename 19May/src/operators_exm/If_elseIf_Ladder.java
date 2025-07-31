package operators_exm;

public class If_elseIf_Ladder {

	public static void main(String[] args) {
		
		int age = 50;
		
		if(age<40) {
			System.out.println("age is less than 40");
		}else if(age<30) {
			System.out.println("age is less than 30");
		}else if(age<20) {
			System.out.println("age is less than20");
		}else if(age < 10) {
			System.out.println("age is less than 10");
		}else {
			System.out.println("Default");
		}
		
	}

}
