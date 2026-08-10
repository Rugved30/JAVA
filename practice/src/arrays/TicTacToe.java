package arrays;

import java.util.Scanner;

public class TicTacToe {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String box[][] = {
				{"_","_","_"},
				{"_","_","_"},
				{"_","_","_"}
		};
		int count=0;
		
		boolean player1 = true;
		boolean player2 = true;
		
		String player1XO = "";
		String player2XO = "";
		
		for(String i[]:box) {
			for(String j:i) {
				System.out.print(" "+j);
			}
			System.out.println();
		}
		
		
		System.out.println("Player1 choose 'X' OR 'O'");
		String userSelect = sc.next();
		player1XO = userSelect;
		
		if(player1XO == "X") player2XO = "O";
		else player2XO = "X";
		
		System.out.println("Starting the game......");
		
		while(true) {
			if(player1) {
				System.out.println("Player1 turn: ");
				int userInput1 = sc.nextInt();
				int userInput2 = sc.nextInt();
				
				box[userInput1][userInput2] = "X";
				
				for(int i=0;i<3;i++) {
					String s1 = "";
					String s2 = "";
					String s3 = "";
					
					for(int j=0;j<3;j++) {
						if(j==0) s1 = box[i][j];
						if(j==1) s2 = box[i][j];
						if(j==2) s3 = box[i][j];
						
						if(s1 == s2 && s2 == s3) {
							count++;
							break;
						}
					}
					if(count>0) break;
				}
				
				player1 = false;
				player2 = true;
			}
			
			if(player2) {
				System.out.println("Player2 turn: ");
				int userInput1 = sc.nextInt();
				int userInput2 = sc.nextInt();
				
				box[userInput1][userInput2] = "O";
				
				player1 = true;
				player2 = false;
			}
			
			if(count>0) break;
			
		}
		
		
	}
}
