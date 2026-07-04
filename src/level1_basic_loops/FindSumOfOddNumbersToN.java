package level1_basic_loops;
import java.util.Scanner;

/* 
START
READ N
SET sum = 0

FOR i = 1 TO N
    IF i MOD 2 != 0 THEN
        SET sum = sum + i
    END IF 
END FOR
PRINT sum
END
*/


public class FindSumOfOddNumbersToN {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 1; i <= n; i++){
            if(i%2 != 0){
                sum = sum+i;
            }
        }
        System.out.println("Sum of odd numbers from 1 to " + n + " is: " + sum);
    
    }

}

/*Dry run
user = 10 so 1 TO 10 odd is 1,3,5,7,9
sum = 1 + 3 + 5 + 7 + 9 = 25

sum = 0+1
sum = 1+3 = 4
sum = 4+5 = 9
sum = 9+7 = 16
sum = 16+9 = 25
*/