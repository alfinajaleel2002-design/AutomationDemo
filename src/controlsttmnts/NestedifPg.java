package controlsttmnts;

public class NestedifPg {

	public static void main(String[] args) {
		int age=20;
		int weight=55;
		 if(age>=18) {
			 if(weight>=50) {
				 System.out.println("Eligible for blood donation");
			 }else {
				 System.out.println("Not eligible weight is less than 50 kg");
			 }
		 }else {
			 System.out.println("Not eligible age is less than 18");
		 }
	}

}
