package arrays;

import java.util.*;
import java.util.stream.Collectors;

public class Program1 {
	
	public void countVowels(char[] arrVowels) {
		int[] newArr = new int[5];
		for(char ar: arrVowels) {
			switch(ar) {
				case 'a':
					newArr[0]++;
					break;
				case 'e':
					newArr[1]++;
					break;
				case 'i':
					newArr[2]++;
					break;
				case 'o':
					newArr[3]++;
					break;
				case 'u':
					newArr[4]++;
					break;
			}
		}
		for(int ar:newArr) System.out.println(ar);
	}
	
	public void vowels(char[] arrVowels) {
		boolean isBoolean = false;
		for(char chr: arrVowels) {
			if(chr == 'a' || chr == 'e' || chr == 'i' || chr == 'o' || chr == 'u') {
				
			}
			else System.out.println(chr + " not a vowel");
		}
	}
	
	public static void main(String[] args) {
		/*char[] arrVowels = {'a','a','o','e','i','o','u'};
		Program1 obj = new Program1();
		obj.countVowels(arrVowels);*/
		// String array to combine
        String[] array = { "Kunal", "You" , "are", "Best" };

        // Using reduce to concatenate strings with a hyphen
        Optional<String> combinedString = Arrays.stream(array)
            .reduce((str1, str2) -> str1 + "-" + str2);

        // Displaying the combined String
        combinedString.ifPresent(System.out::println);
	}
}
