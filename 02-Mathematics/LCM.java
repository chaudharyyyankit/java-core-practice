import java.util.Scanner;

public class LCM {
    static void main() {
        System.out.println("LCM of two Numbers");
        Scanner s = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();

        int res = calculateLCM(a, b);
        System.out.printf("LCM of %d and %d is %d", a,b,res);
    }

    static int calculateLCM(int a, int b){
        int res = Math.max(a, b);
        while (true){
            if (res%a == 0 && res%b == 0){
                return res;
            }
            res++;
        }
    }

}

/*
BETTER and EFFICIENT APPROACH
Euclidean Algorithm:
a*b = LCM(a,b)*GCD(a,b);
 */