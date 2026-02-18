package oops;

class parent{
	int age;
	public void parentMethod() {
		System.out.println("parent properties");
	}
	
}

class Child extends parent{
	public void childMethod() {
		System.out.println("child properties");
	}
}


public class SingleLevelInhrtnc {

	public static void main(String[] args) {
		Child ob=new Child();
		ob.childMethod();
		ob.parentMethod();

	}

}
