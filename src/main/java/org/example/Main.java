
package org.example;

public class Main {

    public static int countEvenNumbers(int a, int b) {
        int[] numbers = {a, b};
        int count = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int a = 4;
        int b = 7;

        int result = countEvenNumbers(a, b);

        System.out.println("So luong so chan: " + result);
    }
}
