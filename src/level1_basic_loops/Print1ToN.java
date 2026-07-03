
/*
START
READ N

FOR i = 1 to N
   PRINT i
END FOR
END
*/

package level1_basic_loops;
import java.util.Scanner; // User input

public class Print1ToN {

        public static void main(String[] args) {

        // 1. Scanner object creating
        Scanner scanner = new Scanner(System.in);

        // 2. User input data (N)
        System.out.print("Enter the value of N: ");
        int n = scanner.nextInt();

        // 3. my Logic (Pseudocode logic to Code )
        System.out.println("Numbers from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        // 4. Scanner close
        scanner.close();
    }
}