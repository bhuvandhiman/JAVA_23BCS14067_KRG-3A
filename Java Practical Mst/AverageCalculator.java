import java.util.ArrayList;
import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        
        System.out.println("Enter numbers: (type 'done' to end)");

        while (true) {
            String input = sc.next();

            if (input.equals("done")) {
                break;
            }

            try {
                int num = Integer.parseInt(input); 
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter valid integer.");
            }
        }

        try {
            if (numbers.size() == 0) {
                throw new ArithmeticException("List is empty, cannot divide by zero.");
            }

            int sum = 0;
            for (int n : numbers) {
                sum += n;
            }

            double avg = (double) sum / numbers.size();
            System.out.println("Average: " + avg);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}