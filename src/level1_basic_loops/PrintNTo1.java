package level1_basic_loops;
import java.util.Scanner; // User input

/* 
START
READ N
FOR i = N to 1
    PRINT i
END FOR
END
*/

public class PrintNTo1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter N value");
        int n = scanner.nextInt();
        System.out.println("Numbers from " + n + " to 1:");

        for(int i = n; i >= 1; i--){   // Logic to print numbers from N to 1
            System.out.print(i + " ");
        }

        scanner.close(); //Scanner close 
    }
    
}
