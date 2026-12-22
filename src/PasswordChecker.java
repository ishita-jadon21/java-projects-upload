import java.util.Scanner;
import java.lang.String;

public class PasswordChecker {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int score = 0;
		//welcome screen
		//prompt user for password
		while (score<5) {
			System.out.println("Please enter your password: ");
			String pwd = input.nextLine();
		
			/*evaluate characteristics
			 * - length
			 * - uppercase
			 * - lowercase
			 * - numbers
			 * - special characters
			 */
			boolean isLength = false;
			boolean isUpper = false;
			boolean isLower = false;
			boolean isNumber = false;
			boolean isSpecial = false;
		
			if (pwd.length()>=12) {
				isLength = true;
			}
		
			for (int i = 0; i < pwd.length(); i++) {
				if (Character.isUpperCase(pwd.charAt(i))) {
					isUpper = true;
				}
			
				if (Character.isLowerCase(pwd.charAt(i))) {
					isLower = true;
				}
			
				if (Character.isDigit(pwd.charAt(i))) {
					isNumber = true;
				}
			
				if (!Character.isLetterOrDigit(pwd.charAt(i))) {
					isSpecial = true;
				}
			}
		
			/* determine score
			 * - +1pt for each characteristic
			 * - score <= 2: needs improvement
			 * - score <=4: moderate
			 * - score = 5: meets all criteria
			 */
		
			if (isLength) {
				score++;
			}
			if (isUpper) {
				score++;
			}
			if (isLower) {
				score++;
			}
			if (isNumber) {
				score++;
			}
			if (isSpecial) {
				score++;
			}
			System.out.println("Your password recieves a score of: "+score);
		
			if (score<=2) {
				System.out.println("Needs Improvement...");
			}
			else if (score<=4) {
				System.out.println("Moderate, can be better.");
			}
			else {
				System.out.println("Well done, you met all the requirements!");
			}
		
			//provide feedback on the password
			if (score<5) {
				System.out.println("Feedback: ");
			}
			if (!isLength) {
				System.out.println("Try using a longer password, the suggested length for a string password is 12 or more characters.");
			}
			if (!isUpper) {
				System.out.println("Try using one or more uppercase letters in your password.");
			}
			if (!isLower) {
				System.out.println("Try using one or more lowercase letters in your password.");
			}
			if (!isNumber) {
				System.out.println("Try using one or more digits in your password.");
			}
			if (!isSpecial) {
				System.out.println("Try using one or more special characters in your password.");
			}

		}
	}

}
