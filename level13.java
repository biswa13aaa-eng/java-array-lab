import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int[] table = new int[10];

        // Input
        System.out.print("Enter a number: ");
        number = input.nextInt();

        // Store multiplication results
        for (int i = 0; i < 10; i++) {
            table[i] = number * (i + 1);
        }

        // Display result
        System.out.println("Multiplication Table:");
        for (int i = 0; i < 10; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }

        input.close();
    }
}