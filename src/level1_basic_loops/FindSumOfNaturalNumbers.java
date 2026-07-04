package level1_basic_loops;
import java.util.Scanner;
/*
START
READ N
SET Sum TO 0
FOR i = 1 to N DO
    SET Sum = Sum + i

END FOR
PRINT Sum
END
*/

public class FindSumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number N: ");
        int N = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum += i;

            System.out.println("i value is " + i + ", bucket(sum) has " + sum);
        }

        System.out.println("The sum of the first " + N + " natural numbers is: " + sum);

    scanner.close();
    }

}
