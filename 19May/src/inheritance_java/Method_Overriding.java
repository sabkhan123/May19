package inheritance_java;

class Bank{
	int getROI() {
		return 0;
	}
}

class SBI{
	int getROI() {
		return 10;
	}
}

class HDFC{
	int getROI() {
		return 20;
	}
}

public class Method_Overriding {

	public static void main(String[] args) {
		
		SBI sb = new SBI();
		System.out.println(sb.getROI());
		
		HDFC hd = new HDFC();
		System.out.println(hd.getROI());

	}

}
