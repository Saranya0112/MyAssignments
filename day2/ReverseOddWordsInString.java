package week2.day2;

public class ReverseOddWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String test = "I am a software tester";		
// Step 1: Split the words into an array
				String[] words = test.split(" ");

// Step 2: Traverse through each word
				for (int i = 0; i < words.length; i++) {

// Step 3: Check if the word is at an odd index
					if (i % 2 == 1) {

// Step 4: Convert word into a character array
						char[] chars = words[i].toCharArray();

// Step 5: Print the characters using another loop (printing reversed)
						for (int j = chars.length - 1; j >= 0; j--) {
							System.out.print(chars[j]);
						}
					}
					else {
// Step 6: Print even index words directly
						System.out.print(words[i]);
					}

// Add space between words
					System.out.print(" ");
				}
	}
}

