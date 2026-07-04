package level1_basic_loops;
import java.util.Scanner; // User input

/*
START
READ N
FOR i = 1 TO N
    IF i MOD 2 equals 0 THEN
        PRINT i
    END IF
END FOR
END */

public class PrintEvenNumbers {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number ");
        int n = scanner.nextInt();
        
        System.out.println("Even numbers from 1 to " + n + ":" );

        for(int i = 1; i <= n; i++){
            if(i % 2 == 0){
                System.out.println(i + " is EVEN");
            }
        }
        scanner.close();

    }
}
