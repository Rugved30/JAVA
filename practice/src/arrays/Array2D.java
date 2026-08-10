package arrays;

import java.util.*;

public class Array2D {
	
	public void example5() {
		Scanner sc = new Scanner(System.in);
		
		int seats[][] = {
				{1,0},{1,1},{0,1},{0,0}
		};
		
		String[][] seatsName = new String[4][2];
		
		System.out.println("Welcome to talkies");
		System.out.println("Enter your name: ");
		String name = sc.next();
		
		System.out.println("Seats available: ");
		for(int i=0;i<seats.length;i++) {
			for(int j=0;j<seats[i].length;j++) {
				if(seats[i][j]==0) {
					System.out.println(i+" "+j);
				}
			}
		}
		
		System.out.println("how many seats do you want to book?");
		int totalSeats = sc.nextInt();
		
		System.out.println("which seats do you want to book?");
		for(int i=1;i<=totalSeats;i++) {
			System.out.println("For " + i + "seat");
			int inp1 = sc.nextInt();
			int inp2 = sc.nextInt();
			seats[inp1][inp2] = 1;
			seatsName[inp1][inp2] = name;
		}
		
		System.out.println("your booking is completed.");
		
		/*for(int i=0;i<seats.length;i++) {
			for(int j=0;j<seats[i].length;j++) {
				System.out.println("["+i+"] ["+j+"] = "+seats[i][j] );
			}
		}*/
		
		for(int i=0;i<seatsName.length;i++) {
			for(int j=0;j<seatsName[i].length;j++) {
				System.out.println("["+i+"] ["+j+"] = "+seatsName[i][j] );
			}
		}
		
	}
	
	public void example4() {
		int seats[][] = {
				{1,0},{1,1},{0,1},{0,0}
		};
		int booked = 0;
		int notBooked = 0;
		for(int i[]: seats) {
			for(int j:i) {
				if(j==0) booked++;
				else notBooked++;
			}
		}
		System.out.println(booked + " " + notBooked);
	}
	
	public void example3(int[][] marks) {
		
		int sum=0;
		for(int i=0;i<marks.length;i++) {
			for(int j=0;j<marks[i].length;j++) {
				sum += marks[i][j];
			}
			System.out.println(sum);
			sum=0;
		}
		
	}
	
	public void example2(int[][] marks) {
		for(int i[]:marks) {
			for(int j:i) {
				System.out.print(j + " ");
			}
		}
	}
	
	public void example1(int[][] marks) {
		for(int i=0;i<marks.length;i++) {
			for(int j=0;j<marks[i].length;j++) {
				System.out.print(marks[i][j] + " ");
			}
		}
	}
	
	public static void main(String[] args) {
		
		int[][] marks = {{12,56,85,65},{1,5,9,6},{34,45,78,89}};
		
		Array2D obj = new Array2D();
		obj.example5();
	}
}

