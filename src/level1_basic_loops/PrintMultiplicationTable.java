package level1_basic_loops;
import java.util.Scanner; // User input

/*
START
READ number                          //Number same 10*1 10*2 
FOR i = 1 TO 10
    SET result = number * i           // here loop run i
    PRINT number, "x", i, "=", result    number * i  
END FOR
END

*/

public class PrintMultiplicationTable {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number ");
        int n = scanner.nextInt();
        
        System.out.println("Multiplication table of " + n + ":" );

        for(int i = 1; i <= 10; i++){
            int results = n * i;
            System.out.println(n + " * " + i + " = " + results);
        }
        scanner.close();

    }
    
}

