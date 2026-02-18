package objmthdpkg;

public class Banck {
	
	String name;
	int accountNoumber;
	int balance;
	String branch;

	public static void main(String[] args) {
		Banck ob1=new Banck();
		ob1.name="assd";
		ob1.accountNoumber=000123;
		ob1.balance=15000;
		ob1.branch="alapuzha";
		ob1.BankDetails();
		
		Banck ob2=new Banck();
		ob2.name="sdfg";
		ob2.accountNoumber=000124;
		ob2.balance=2400;
		ob2.branch="fgfdf";
		ob2.BankDetails();

	}
	public void BankDetails(){
		System.out.println(name);
		System.out.println(accountNoumber);
		System.out.println(balance);
		System.out.println(branch);
	}
	

}
