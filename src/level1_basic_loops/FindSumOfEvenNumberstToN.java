package level1_basic_loops;
import java.util.Scanner;

/*
START
READ N 
SET sum = 0
FOR i = 1 to N DO
    IF i MOD 2 = 0 THEN 
        sum += i
    ENDIF
ENDFOR
PRINT sum

*/
public class FindSumOfEvenNumberstToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int N = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        System.out.println("Sum of even numbers from 1 to " + N + " is: " + sum);

    }
}

/*Dry run
user = 10 so 1 TO 10 even is 2,4,6,8,10
sum = 2 + 4 + 6 + 8 + 10 = 30

sum = 0+2 
sum 2+4 = 6
sum 6+6 = 12
sum 12+8 = 20
sum 20+10 = 30

*/