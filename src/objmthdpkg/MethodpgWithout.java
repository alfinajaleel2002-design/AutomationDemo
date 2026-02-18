package objmthdpkg;

public class MethodpgWithout {

	public static void main(String[] args) {
		MethodpgWithout ob=new MethodpgWithout();
		ob.add();
		ob.sub(50, 30);
		int m=ob.mul();
		System.out.println("mul="+m);
		double d=ob.div(50, 2.0);
		System.out.println("div="+d);
	
	}
	//Method using without parameters and return type 
public void add() {
	int a=10,b=20;
	int sum=a+b;
System.out.println("Add="+sum);
}
//Method without return type and with parameters

public void sub(int a,int b) {
	int c=a-b;
	System.out.println("sub="+c);
}

//Method with return type and with out parameters
  public int mul() {
	int a=10, b=20, c;
	c=a*b;
	return c;
  
  }
  //method with return type and with parameters
  public double div(double a,double b)
  {
	  double c=a/b;
	  return c;
  }
}
