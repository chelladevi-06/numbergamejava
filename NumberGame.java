import java.util.*;
public class NumberGame 
{
public static void main(String[] args) 
{
Scanner sc = new Scanner(System.in);
Random rand = new Random();
int totalScore = 0;
boolean playAgain = true;
System.out.println("Welcome to the Number Guessing Game!");
while (playAgain) 
{
int lower = 1, upper = 100;
int randomNumber = rand.nextInt(upper - lower + 1) + lower;
int maxAttempts = 7;
int attempts = 0;
boolean guessedCorrectly = false;
System.out.println("\nI have chosen a number between " + lower + " and " + upper + ".");
System.out.println("You have " + maxAttempts + " attempts to guess it.");
while (attempts < maxAttempts) {
System.out.print("\nEnter your guess: ");
int guess = sc.nextInt();
attempts++;
if (guess == randomNumber) 
{
System.out.println("Correct! You guessed it in " + attempts + " attempts.");
guessedCorrectly = true;
totalScore += (maxAttempts - attempts + 1) * 10; // higher score for fewer attempts
break;
} 
else if (guess < randomNumber) 
{
System.out.println("Too low! Try again.");
} else 
{
System.out.println("Too high! Try again.");
}
}
if (!guessedCorrectly) 
{
System.out.println("You've used all attempts. The correct number was: " + randomNumber);
}
System.out.println("\nYour current score: " + totalScore);
System.out.print("\nDo you want to play again? (yes/no): ");
String response = sc.next().toLowerCase();
playAgain = response.equals("yes");
}
System.out.println("\nGame Over! Your final score is: " + totalScore);
sc.close();
}
}