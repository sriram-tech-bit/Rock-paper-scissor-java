package com.test;
import java.util.*;
public class Launch {

	public static void main(String[] args) {
		Random rand=new Random();
	    String[] choices={"rock","paper","scissor"};
	    int index=rand.nextInt(choices.length);
	    String computer_choices=choices[index];
	    
	   System.out.println("Hello user Choose enter Rock or paper or scissor");
	Scanner scan =new Scanner(System.in);
	
	  String val=scan.nextLine();
	    String data=val.toLowerCase();
	    if(!data.equals("rock") && !data.equals("paper") &&!data.equals("scissor")){
	        System.out.println("Hello user enter valid input choose rock or paper or scissor");
	    }
	    else{
	        System.out.println("Computer choose:"+computer_choices);
	        System.out.println("You choose:"+data);
	        if(computer_choices.equals(data)){
	            System.out.println("The Match tie");
	        }
	        else if((data.equals("paper") &&computer_choices.equals("rock")) || (data.equals("scissor") && computer_choices.equals("paper")) 
	        ||(data.equals("rock") && computer_choices.equals("scissor") )){
	            System.out.println("You won the game");
	        }
	        else{
	            System.out.println("Computer won the game");
	        }
	        
	        
	        
	    }
	    
	    
	     
	}


	

}
