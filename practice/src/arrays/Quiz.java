package arrays;

import java.util.Scanner;

public class Quiz {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int points = 0;
		String quiz[][] = {
				{"5+3??","1","8","3","5","8"},
				{"Prime Minister of India?","Rahul Gandhi","Draupaudi Murmu","Manmohan Singh","Narendra Modi","Narendra Modi"},
				{"Latest movie which is based on spy?","Jagga Jasus","Dhurandhar","Raazi","DDLJ","Dhurandhar"},
		};
		
		for(String i[]:quiz) {
			System.out.println("Q: "+i[0]);
			for(int j=1;j<=4;j++) {
				System.out.println(j+": " + i[j]);
			}
			System.out.println("Write your answer: ");
			int userInput = sc.nextInt();
			
			if(i[userInput].equals(i[5])) {
				System.out.println("Correct answer.");
				points++;
			}
			else System.out.println("Wrong answer.");
			
			System.out.println("---------");
		}
		System.out.println("You scored: "+points);
	}
}
