package objmthdpkg;

public class Employeee {
	int emId;
	String emName;
	int age;
	String quali;
	static String instituteName="Luminar";
	
	//parameterized constructor
	public Employeee(int emId, String emName, int age, String quali) {
		this.emId=emId;
		this.emName=emName;
		this.age=age;
		this.quali=quali;
		
		
	}
	
	public void printDetails() {
		System.out.println("Employee id= "+emId);
		System.out.println("Employee name= "+emName);
		System.out.println("Employee Age= "+age);
		System.out.println("Employee Qualification= "+quali);
		
	}

	public static void main(String[] args) {
		
	Employeee ob=new Employeee (101,"AADHYA",20,"BCA");
	ob.printDetails();
	Employeee ob2=new Employeee(102,"asjdk",23,"MCA");
	ob2.printDetails();
	}
	

}
