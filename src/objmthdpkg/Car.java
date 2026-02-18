package objmthdpkg;

public class Car {
	String model;
	String color;
	String brand;

	public static void main(String[] args) {
		Car car1=new Car();
		car1.model="Swift";
		car1.color="black";
		car1.brand="maruti";
		car1.carDetails();
		
		Car car2=new Car();
		car2.model="Nexon";
		car2.color="white";
		car2.brand="Tata";
		car2.carDetails();
		
		Car car3=new Car();
		car3.model= "XUV300";
		car3.color="red";
		car3.brand="Mahindra";
		car3.carDetails();

	}
    public void carDetails() {
    	System.out.println(model);
    	System.out.println(color);
    	System.out.println(brand);
    }
}
