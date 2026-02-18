package oops;
class Member{
	String name;
	int age;
	String phoneNumber;
	String address;
	int salary;
	
	void printDetails() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("ph: "+phoneNumber);
		System.out.println("address: "+address);
		System.out.println("salary: "+salary);
	}
	
}
class Employee extends Member{
	String Memberspecialization;
}
class Manager extends Member{
	String deptSpecialization;
}


public class EmployyeQstion {
	public static void main(String[] args) {
		Employee ob=new Employee();
		ob.name="Aradhya";
		ob.age=34;
		ob.phoneNumber="9876565543";
		ob.address="hdnfk";
		ob.salary=24000;
		ob.printDetails ();
		
		Manager ob1=new Manager();
		ob1.name="akila";
		ob1.age=24;
		ob1.phoneNumber="9876543298";
		ob1.address="dhjfjjkkkd";
		ob1.salary=40000;
		ob1.printDetails ();
		

	}

}
