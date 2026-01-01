package com.prabhashatmmachine;

import java.util.Scanner;

public class Atm {
	public static void main(String[] args) {
		
		double bankBalance =2000.00;
		
		int pin=1112;
		
		int userPin=0;
		
		int attempts = 0;
		
		char wantToContinue;
		
		Scanner sc=new Scanner(System.in);
		
		while(attempts<3)
		{ 
			
			   System.out.println("Enter your four digits pin...");
			   if(sc.hasNextInt()) {
			   
		         userPin=sc.nextInt();
		         
		         
			   
		     if(userPin==pin) {
		    	 do {
		    		 System.out.println("\n......Welcome to Atm app.....");
		    		 System.out.println("1.Check your balance");
		    		 System.out.println("2.Deposit your Amount");
		    		 System.out.println("3.Withdraw ypur Amount"); 
		    		 System.out.println("4.Exit");
		    		 
		    		 System.out.println("...Enter your Choice");
		    		 int choice=sc.nextInt();
		    		 if(choice==1)
		    		 {
		    			 System.out.println("Your current balance is"+bankBalance);
		    			 
		    		 }
		    		 else if(choice==2)
		    		 {
		    			 System.out.println("Enter the amout to Deposit");
		    			 int deposit=sc.nextInt();
		    			 if(deposit>0) {
		    				  bankBalance+=deposit;
		    				  System.out.println("Deposit Sucessfull.... Your new Bankbalance is "+(bankBalance));
		    			 }
		    			 else {
		    				 System.out.println("Invalid Deposit Amount");
		    			 }
		    		 }else if (choice==3)
		    		 {
		    			 System.out.println("Enter amount to Withdraw");
		    			 int withdraw =sc.nextInt();
		    			 if(withdraw>0) 
		    			 {
		    				if(withdraw<=bankBalance) 
		    				{
		    					bankBalance-=withdraw;
		    					System.out.println("Withdraw Sucesss.... Reaminng amount  "+(bankBalance));
		    				}
		    				else
		    				{
		    					System.out.println("Insfficent fund");
		    				}
		    			 }
		    			 else
		    			 {
		    				 System.out.println("Invalid withdraw amount...");
		    			 }
		    		 }
		    		 else if(choice==4)
		    		 {
		    			 System.out.println("Thankyou for using Atm...");
		    			 
		    		 }else
		    		 {
		    			 System.out.println("Invalid choice");
		    		 }
		    		 System.out.println("Do you want to continue..(Y/N)");
		    		 wantToContinue=sc.next().charAt(0);
		    		
		    	 }while(wantToContinue=='Y');
		    	 
		    	break;
		     }
		     else {
		    	 attempts++;
		    	 System.out.println("Incorrect pin..."+(3-attempts)+" Attempts left");
		    	 if(attempts==3) {
		    		 System.out.println("Account Blocked... Try again after 24 hours");
		    	 }
		     }
			
			
		}   
	     else {
	    	System.out.println("Enter valid pin value..."); 
	    	break;
	      }
		
		}
	}

}
	
