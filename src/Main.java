import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] questions = {"1.Which is the first programming language",
                "2.Which is the most secured programming language",
                "3.Which is most used programming language",
                "4.Which is easiest programming language"};
        String[][] options = {{"1.C", "2.Java", "3.Plankalkül", "4.python"},
                {"1.Rust", "2.Java", "3.Golang", "4.python"},
                {"1.C++", "2.Java", "3.python", "4.javascript"},
                {"1.C", "2.kotlin", "3.javascript", "4.python"}};
        int choice;
        int[] guess = {3, 1, 4, 4};
        int total_marks = 0;
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            if (choice == guess[i]) {
                System.out.println("********");
                System.out.println("CORRECT");
                System.out.println("********");
                total_marks+=10;
            } else {
                System.out.println("********");
                System.out.println(" WRONG ");
                System.out.println("********");
            }

        }
        System.out.println("TOTAL MARKS : " + total_marks);
    }
}