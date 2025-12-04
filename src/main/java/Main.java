import java.util.Scanner;

public class Main {
    public static  void main (String[] args) {

        String [] questions = {
                "* Which planet is known as the Red Planet?",
                "* What is the capital of Japan?",
                "* Which programming language is primarily used for Android development?",
                "* What is the chemical symbol for gold?",
                "* Who wrote Harry Potter?",

        };

        String[][] answers = {
                {"1. Venus", "2. Mars", "3. Jupiter", "4. Mercury"},
                {"1.Seoul ", "2. Beijing", "3. Osaka", "4. Tokyo"},
                {"1. Java", "2. Python", "3. Swift", "4. Ruby"},
                {"1. Au", "2. Ag", "3. Go", "4. Gd"},
                {"1. J.R.R. Tolkien", "2. George R.R. Martin", "3. J.K. Rowling", "4. Stephen King"},

        };

        int [] answer = {2, 4, 1, 1, 3};
        int score =0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("--------------------------");
        System.out.println("Welcome to our Quiz game 😁");
        System.out.println("--------------------------");

        for (int i = 0; i < questions.length ; i++) {
            System.out.println(questions[i]);

            for ( String option : answers[i]) {
                System.out.println(option);

            }

            System.out.print("Enter Your guess : ");
            guess = scanner.nextInt();

            if (guess == answer[i]){

                System.out.println("--------------------------");
                System.out.println("CORRECT ✅ !");
                System.out.println("--------------------------");
                score++;
            } else {

                System.out.println("--------------------------");
                System.out.println("WRONG ❌ ");
                System.out.println("--------------------------");
            }


        }


        System.out.println("Your final score is : " + score + " out of " + questions.length);
        scanner.close();


    }
}
