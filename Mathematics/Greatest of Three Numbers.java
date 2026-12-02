import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        int temp=Math.max(b,c);
        
         System.out.print(Math.max(a,temp));

        
    }
}

// Examples:

// Input: a = 10, b = 3, c = 2
// Output: 10
// Explanation: 10 is greatest among the three 

// Input: a = -4, b = -3, c = -2
// Output: -2
// Explanation: -2 is greatest among the three