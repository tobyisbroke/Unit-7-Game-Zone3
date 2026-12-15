import java.util.Scanner;

public class SecretPhrase {
    public static void main(String[] args) {
        String phrase = "GO TEAM";
        int length = phrase.length();
        char[] display = new char[length];

        for (int i = 0; i < length; i++) {
            if (Character.isLetter(phrase.charAt(i))) {
                display[i] = '*';
            } else {
                display[i] = phrase.charAt(i);
            }
        }

        Scanner input = new Scanner(System.in);
        boolean solved = false;

        System.out.println("Guess the secret phrase one letter at a time!");

        while (!solved) {
            System.out.println("Phrase: " + new String(display));
            System.out.print("Guess a letter: ");
            String entry = input.nextLine().trim().toUpperCase();

            if (entry.length() != 1 || !Character.isLetter(entry.charAt(0))) {
                System.out.println("Please enter a single letter.");
                continue;
            }

            char guess = entry.charAt(0);
            boolean found = false;

            for (int i = 0; i < length; i++) {
                if (phrase.charAt(i) == guess) {
                    display[i] = guess;
                    found = true;
                }
            }

            if (found) {
                System.out.println("Yes, " + guess + " is in the phrase.");
            } else {
                System.out.println("Sorry, " + guess + " is not in the phrase.");
            }

            solved = true;
            for (int i = 0; i < length; i++) {
                if (display[i] == '*') {
                    solved = false;
                }
            }
        }

        System.out.println("Phrase: " + new String(display));
        System.out.println("Congratulations! You guessed the phrase: " + phrase);
        input.close();
    }
}