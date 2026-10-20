import java.util.*;
public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int numberToGuess = rand.nextInt(100) + 1;
        int attempts = 0;
        int maxAttempts = 7;
        int score = 100;
        System.out.println("=== NUMBER GUESSING GAME ===");
        System.out.println("Maine 1 se 100 ke beech ek number socha hai.");
        System.out.println("Tumhare paas " + maxAttempts + " chances hain!");
        while (attempts < maxAttempts) {
            System.out.print("Apna guess dalo: ");
            int guess = sc.nextInt();
            attempts++;
            if (guess == numberToGuess) {
                System.out.println("CONGRATULATIONS! Sahi pakda!");
                System.out.println("Attempts: " + attempts + " Score: " + score);
                break;
            } else if (guess < numberToGuess) {
                System.out.println("Bada number socho ^");
            } else {
                System.out.println("Chota number socho v");
            }
            score -= 10;
            System.out.println("Bache hue chances: " + (maxAttempts - attempts) + "\n");
        }
        if (attempts == maxAttempts) System.out.println("GAME OVER! Number tha: " + numberToGuess);
        sc.close();
    }
}