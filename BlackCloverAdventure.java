//myName: Danyri Legette
import java.util.Scanner;
public class BlackCloverAdventure {
	
	public static void main(String[] args) {
		
		
		Scanner key = new Scanner(System.in);
		int courage = 5;
		boolean withSquad = true; 
		
		System.out.println("Welcome to the Black Clover Seabed Temple Adventure!");
		System.out.println("You are Asta of the Black Bulls enterting the Seabed Temple.");
		System.out.println("Make wise choices, Captain Yami is watching!");
		
		//Starting adventure
		
		//Gisfo's Game : Temple Battle Royale
		System.out.println("Gifso the high priest appears and challenges you to a game.");
        System.out.println("Do you accept Gifso’s game (a), refuse and fight (b), or sneak away (c)?");
        
    
        String choice1 = key.nextLine();
        

		if(choice1.equalsIgnoreCase("a")) {
			System.out.println("Gisfo's summons his priest!");
			System.out.println("Do you fight alone (a) or fight with your team (b)?");
			
			String choice2 = key.nextLine();
			
	    if(choice2.equalsIgnoreCase("a")) {
	    	courage = 2;
	    	if(courage < 4) {
	    		System.out.println("You fought bravely but you were overwhelmed by the priests.");
	    		System.out.println("Ending 1: Temple loss.");
	    	}else{
	    		System.out.println("You fought hard and your determination shocked the priests.");
	    		System.out.println("Ending 2: Lone Victor!");
	    		
	    	}
	    }else if(choice2.equalsIgnoreCase("b")) {
	    	System.out.println("You fight with the Black Bulls and win!");
	    	System.out.println("Ending 3: Squad Victory!");
	    }else{
	    	System.out.println("You hesitated and was defeated by the priests!");
	    	System.out.println("Ending 4: Hesitation is Death.");
	    	
	    	} 

	  //Fight Vetto
		}else if(choice1.equalsIgnoreCase("b")) {
	    	System.out.println("You rush into a battle with Vetto the Despair!");
	    	System.out.println("Do you fight alone (a) or fight with your team (b)?");
	    	
	    	String choice2 = key.nextLine();
	    	
	    	if(choice2.equalsIgnoreCase("a")) {
	    		withSquad = false;
	    		
	    	}else if(choice2.equalsIgnoreCase("b")) {
	    		withSquad = true;
	    		
	    	}else{
	    		System.out.println("You faltered, and Vetto defeated you instantly!");
	    		System.out.println("Ending 5: Frozen by Fear.");
	    		return;
	    	}
	    	
	    	//Battle with Vetto Continues
	    	
	    	System.out.println("The fight with Vetto continues!");
	    	System.out.println("Do you attack Vetto recklessly (a) or wait to fight defensively with your squad (b)?");
	    	
	    	String choice3 = key.nextLine();
	    	
	    	if(choice3.equalsIgnoreCase("a")) {
	    		if(withSquad && courage > 3) {
	    			System.out.println("Reckless attacks and squad support defeated Vetto!");
	    			System.out.println("Ending 6: Reckless Hero.");
	    			
	    		}else{
	    			System.out.println("You attacked recklessly, but didn't have enough support!");
	    			System.out.println("Ending 7: Defeated by Vetto.");
	    		}
	    	}else if(choice3.equalsIgnoreCase("b")) {
	    		if(withSquad) {
	    			
	    			System.out.println("You defended patiently with your squad and found an opening to attack!");
	    			System.out.println("Ending 8: Squad Win!");
	    			
	    		}else{
	    			System.out.println("You defended bravely but Vetto overwhelmed you!");
	    			System.out.println("Ending 9: Heroic Sacrifice.");
	    		}
	    	}else{
	    		
	    		System.out.println("You hesitated and Vetto's attack ended the battle.");
	    		System.out.println("Ending 10: Stalling led to Defeat.");
	    	}
	    	//Sneaking Away
	    }else if(choice1.equalsIgnoreCase("c")) {
	    	System.out.println("You sneak away instead of fighting.");
	    	System.out.println("Do you want to explore the treasure room (a), or follow the smell of food (b)?");
	    	String choice2 = key.nextLine();
	    	
	    	if(choice2.equalsIgnoreCase("a")) {
	    	System.out.println("You find a treasure room full of gold!");
	    	System.out.println("But the temple seals you in forever.");
	    	System.out.println("Ending 11: Greedy for Treasure.");
	    	
	    	}else if(choice2.equalsIgnoreCase("b")) {
	    		System.out.println("Charmy is cooking a delicious feast!");
	    		System.out.println("You start eating and you forget about the battle.");
	    		System.out.println("Ending 12: Charmy's Feast.");
	    		
	    	}else{
	    		System.out.println("You got lost in the temple.");
	    		System.out.println("Ending 13: Lost Forever.");
	    	}
	    	
	    }else{
    		System.out.println("Invalid choice! The magic sweeps you away.");
    		System.out.println("Ending 14: Washed Away by Magic.");
	    		
	    }
		//Final Output
		System.out.println("Thanks for playing!");
	    			
	    		}
	    	}
		
			
		



