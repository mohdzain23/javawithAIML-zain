package com.games;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissorS {
	// Improved ASCII Art Display Method
	public static void showChoice(int choice) {
	    switch (choice) {

	        case 1: // ROCK
	            System.out.println("╔════════════════════════════════════╗");
	            System.out.println("║              ROCK 🪨              ║");
	            System.out.println("╚════════════════════════════════════╝");
	            System.out.println("            _______                 ");
	            System.out.println("        ---'   ____)                ");
	            System.out.println("              (_____)               ");
	            System.out.println("              (_____)               ");
	            System.out.println("              (____)                ");
	            System.out.println("        ---.__(___)                 ");
	            System.out.println("                                    ");
	            System.out.println("        🪨 ROCK CRUSHES SCISSORS!    ");
	            break;

	        case 2: // PAPER
	            System.out.println("╔════════════════════════════════════╗");
	            System.out.println("║             PAPER 📄              ║");
	            System.out.println("╚════════════════════════════════════╝");
	            System.out.println("             _______                ");
	            System.out.println("         ---'   ____)____           ");
	            System.out.println("                   ______)          ");
	            System.out.println("                  _______)          ");
	            System.out.println("                 _______)           ");
	            System.out.println("         ---.__________)            ");
	            System.out.println("                                    ");
	            System.out.println("        📄 PAPER COVERS ROCK!       ");
	            break;

	        case 3: // SCISSORS
	            System.out.println("╔════════════════════════════════════╗");
	            System.out.println("║           SCISSORS ✂️             ║");
	            System.out.println("╚════════════════════════════════════╝");
	            System.out.println("             _______                ");
	            System.out.println("         ---'   ____)____           ");
	            System.out.println("                   ______)          ");
	            System.out.println("                __________)         ");
	            System.out.println("               (____)               ");
	            System.out.println("         ---.__(___)                ");
	            System.out.println("                                    ");
	            System.out.println("       ✂️ SCISSORS CUT PAPER!       ");
	            break;
	    }

	    System.out.println("\n══════════════════════════════════════\n");
	}
    public static String getChoice(int choice) {
    	switch(choice) {
    	case 1 -> {
    		return"Rock";
    	}
        case 2 -> {
        	return"Paper";
        }	
        case 3 -> {
        	return"Scissor";
        }
        default -> {
        	return "invalid";
        }

    	}
    }
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		System.out.println("=========================================");
		System.out.println("ROCK PAPER SCISSORS");
		System.out.println(" USER V/S COMPUTER");
	    System.out.println("==========================================");
	    
	    boolean playagain = true;
	    
	    while(playagain) {
	    	System.out.println("choose your option:");
	    	System.out.println("1. ROCK");
	    	System.out.println("2. PAPER");
	    	System.out.println("3. SCISSORS");
	    	int userInput = sc.nextInt();
	    	
	    	if(userInput < 1 || userInput >3) {
	    		System.out.println("invalid choice.please select 1,2 or3");
	    		continue;	
	    	}
	    	
	    	int computerchoice = random.nextInt(3)+1; 
	    	
	    	System.out.println("User Choice:"+getChoice(userInput));
	    	showChoice(userInput);
	    	
	    	System.out.println("computer Choice:"+getChoice(computerchoice));
	    	showChoice(computerchoice);
	    	
	    	if(userInput == computerchoice) {
	    		System.out.println("it's draw");
	    	}else if( (userInput ==1 && computerchoice ==3) || (userInput ==2 && computerchoice ==1) || (userInput ==3 && computerchoice ==2)) {
	    		System.out.println("congratulations you win !!!");
	    	}else {
	    		System.out.println("computer wins !!!");
	    	}
	    	
	    	System.out.println("do you want to continue or not (y/n)");
	    	char answer = sc.next().charAt(0);
	    	if(answer == 'n' || answer == 'N') {
	    		playagain = false;
	    	}
	    
	    	}
            System.out.println("thank you for playing");
            sc.close();
	    }
	}



