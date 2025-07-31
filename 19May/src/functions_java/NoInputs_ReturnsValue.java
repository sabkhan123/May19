package functions_java;

class Return{
	int add() {
		int x,y,result;
		x=50;
		y=90;
		result=x+y;
		return result;
	}
}

public class NoInputs_ReturnsValue {

	public static void main(String[] args) {
		
		Return obj = new Return();
	//  int res = obj.add();
	//	System.out.println(res);
		System.out.println(obj.add());
		
	}

}
