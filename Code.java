package Project;

import java.util.Scanner;

public class Oppish {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.print("Enter a sentence: ");
		String sentence = userinput.nextLine();
		StringBuilder result = new StringBuilder();
		
		for (int i = 0; i < sentence.length(); i++) {
			
			char character = sentence.charAt(i);
			char lower = Character.toLowerCase(character);
			
			result.append(character);
			
			if (isConsonant(lower)) {
				if (i == sentence.length() - 1 ||
					!isConsonant(Character.toLowerCase(sentence.charAt(i + 1)))) {
					
					result.append("opp");
				}
			}
		}
		
		System.out.println(result.toString());
	}
	
	public static boolean isConsonant(char character) {
		return Character.isLetter(character) &&
				"aeiouy".indexOf(character) == -1;
	}
}
