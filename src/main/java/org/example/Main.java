import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Task 1
        System.out.print("Enter a number: ");
        int number = in.nextInt();

        if (number > 7) {
            System.out.println("Hello");
        }

        in.nextLine(); // clear buffer

        // Task 2
        System.out.print("Enter a name: ");
        String name = in.nextLine();

        if ("John".equals(name)) {
            System.out.println("Hello, John");
        } else {
            System.out.println("There is no such name");
        }

        // Task 3
        System.out.print("Enter array size: ");
        int size = in.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            numbers[i] = in.nextInt();
        }

        System.out.println("Elements divisible by 3:");

        for (int num : numbers) {
            if (num % 3 == 0) {
                System.out.println(num);
            }
        }

    }
}
