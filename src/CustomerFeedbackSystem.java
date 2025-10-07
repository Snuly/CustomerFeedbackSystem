import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CustomerFeedbackSystem {

    private static final int MAX_FEEDBACKS = 5;
    private static final ArrayList<Feedback> feedbackList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        while (true) {
            //Main menu print statements
            System.out.println("\nCustomer Feedback System:");
            System.out.println("1. Submit Feedback");
            System.out.println("2. View Feedback");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            //Catch exception for menu choice
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); //consume newline

                switch (choice) {
                    case 1 -> submitFeedback();
                    case 2 -> viewFeedback();
                    case 3 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid number option. Please try again.");
                }
            } catch (InputMismatchException e) {
                //if input is not a number, throws different exception
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); //clear invalid input
            }
        }
    }

    // Submit method, debugs and adds feedback to list
    private static void submitFeedback() {
        //feedback limit checker
        if (feedbackList.size() >= MAX_FEEDBACKS) {
            System.out.println("Maximum feedback limit reached.");
            return;
        }

        try {
            System.out.print("Enter rating (1 to 5): ");
            int rating = scanner.nextInt();
            scanner.nextLine(); //consume newline

            if (rating < 1 || rating > 5) {
                System.out.println("Invalid rating. Please enter a number between 1 and 5.");
                return;
            }

            System.out.print("Enter comment (up to 5 words): ");
            String comment = scanner.nextLine().trim();

            if (comment.isEmpty()) {
                System.out.println("Comment cannot be empty.");
                return;
            }

            //splits comment into multiple words, allowing the use of length to find out how many words exist in the comment
            String[] words = comment.split("\\s+");
            if (words.length > 5) {
                throw new CommentTooLongException("Comment exceeds 5 words.");
            }

            //creates and adds the feedback object containing the rating and comment to the feedback list
            feedbackList.add(new Feedback(rating, comment));
            System.out.println("Feedback submitted successfully.");

        } catch (InputMismatchException e) {
            System.out.println("Invalid rating. Please enter a number between 1 and 5.");
            scanner.nextLine(); //clear buffer
        } catch (CommentTooLongException e) {
            System.out.println(e.getMessage());
        }
    }

    //view all feedback items
    private static void viewFeedback() {
        if (feedbackList.isEmpty()) {
            System.out.println("No feedback available.");
        } else {
            System.out.println("\nFeedback List:");
            int index = 1;
            for (Feedback fb : feedbackList) {
                System.out.println(index + ". " + fb);
                index++;
            }
        }
    }
}
