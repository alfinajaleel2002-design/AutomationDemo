package objmthdpkg;

import java.util.Scanner;

public class Vowalcount {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a string : ");
		String s=sc.next();
		Vowalcount ob=new Vowalcount();
		int VwlCnt=ob.VowalCount(s);
		System.out.println("Vowel count in entered stering="+VwlCnt);
	}
 public int VowalCount(String s)
 {
	 int count=0;
	 for (int i=0;i<s.length();i++) {
		 char ch=s.charAt(i);
		 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			 count++;
		 }
	 }
	 return count;
 }
}
