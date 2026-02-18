package arraykg;
import java.util.Scanner;
public class MultiArrayNestedScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc= new Scanner(System.in);
     int[][] ar =new int[3][2];
     System.out.println("Enter Numbers : ");
     for(int i=0;i<3;i++)
     {
    	 for (int j=0;j<2;j++)
    	 {
    		ar[i][j] =sc.nextInt();
    	 }
     }
     System.out.println("Entered Numbers : ");
 //    for (int i=0;i<3;i++)
   //  {
    //	 for(int j=0;j<2;j++)
    // {
    //		 System.out.print(ar[i][j]+" ");
    //	 }
    //	 System.out.println();
    // }
        for(int[] row:ar) {     //for each loop
        	for(int value:row) {
        		System.out.print(value+"  ");
        	}
        	System.out.println();
        }
     
	}

}
