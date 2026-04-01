import java.util.Scanner;

class NumberCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] arr = new int[5];

        // Input
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }

        // Check each number
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                if (arr[i] % 2 == 0) {
                    System.out.println(arr[i] + " is positive and even");
                } else {
                    System.out.println(arr[i] + " is positive and odd");
                }
            } 
            else if (arr[i] < 0) {
                System.out.println(arr[i] + " is negative");
            } 
            else {
                System.out.println(arr[i] + " is zero");
            }
        }

        // Compare first and last element
        if (arr[0] == arr[arr.length - 1]) {
            System.out.println("First and last elements are equal");
        } 
        else if (arr[0] > arr[arr.length - 1]) {
            System.out.println("First element is greater than last");
        } 
        else {
            System.out.println("First element is less than last");
        }

        input.close();
    }
}