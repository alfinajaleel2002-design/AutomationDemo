package objmthdpkg;

public class AreaShapes {

	public static void main(String[] args) {
		AreaShapes ob=new AreaShapes();
		ob.tri();
		ob.cirl(5);
		int s=ob.sqr();
		System.out.println("Area of Square="+s);
		double d=ob.rec(5,5);
		System.out.println("Area of rectangle="+d);

	}
	//Method using without parameters and return type 
public void tri() {
	int b=10,h=20;
	double ar=0.5*b*h;
System.out.println("Area of Triangle="+ar);
}
//Method without return type and with parameters

public void cirl(int r) {
	double c=3.14*r*r;
	System.out.println("Area of circle="+c);
}
//Method with return type and with out parameters
public int sqr() {
	int a=10,s;
	s=a*a;
	return s;
}
//method with return type and with parameters
public double rec(double l,double b)
{
	  double d=l*b;
	  return d;
}
}