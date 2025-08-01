package GeneralProgram;

import java.util.Scanner;

public class palindrom {

	public static void main(String[] args) {
		
       Scanner scan = new Scanner(System.in);
       
       System.out.println("pls enter the number to check whether itis palindrom or not");
       
       int num = scan.nextInt();
      
       int result=0;  //121
       
       int pal=num;
       
       while(num > 0) {    //121,12,1
    	   
    	   int rem= num % 10;            //1,2,1  
    	 
    	   result= result*10 +rem;   //1,12,121;
    	   
    	 num= num/10;
    	   
       }
       
       	if(pal==result) {
       		
       		System.out.println("this number is palindrom number");
       		
       	}else {
       		System.out.println("this number is not palindrom number");
       	}
	}

}
