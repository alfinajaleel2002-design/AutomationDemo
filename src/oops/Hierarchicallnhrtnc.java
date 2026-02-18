package oops;

class Animalll {
	public void animalMethod() {
		System.out.println("Animal properties");
	}
}
class Lion extends Animalll{
	public void lionMrthod() {
		System.out.println("lion properties");
	}
}
class Tiger extends Animalll{
	public void tigerMrthod() {
		System.out.println("Tiger properties");
	}
}

public class Hierarchicallnhrtnc {

	public static void main(String[] args) {
		Tiger ob=new Tiger();
		ob.tigerMrthod();
		ob.animalMethod();
		
		Lion ob1=new Lion();
		ob1.lionMrthod();
		ob1.animalMethod();
		

	}

}
