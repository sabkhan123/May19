package constructors_java;

class Box{
	
	double width, length, depth;
	
	Box(){
		width=0;
		length=0;
		depth=0;
	}
	
	Box(double w, double h, double d){
		width=w;
		length=h;
		depth=d;
	}
	
	Box(double len){
		width=length=depth=len;
	}

double volume() {
	return(width*length*depth);
}
}

public class Constructor_Overloading {

	public static void main(String[] args) {
		
		Box b = new Box(20,20,2);
		System.out.println(b.volume());
		

	}

}
