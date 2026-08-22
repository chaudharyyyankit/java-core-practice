import java.util.Scanner;

public class Main {
    // main entry point
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.next();
        greet(name); //calling the function greet, passing name as argument

        // if we call if the method is not declared with static keyword
        Main obj = new Main(); // need to create object here it is 'obj'
        obj.sayMyName(name);   // now 'obj' has the method which is sayMyName()

        // swap
        System.out.println("Give me two ints and I will swap them for you: ");
        System.out.print("Enter num1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();
        System.out.printf("Before swapping num1 is %d and num2 is %d", num1, num2);
        System.out.println();
        swap(num1, num2);
        // But did values actually swept? //NOOOO
        System.out.println(num1); //still original num1
        System.out.println(num2); // still original num2
        // because when we called swap(num1, num2) 
        // In jave there is no pass by ref. we just do pass by value, so the actual value the variable was pointing does not change that still points to the og only the value was passed to the method called swap
        
        //Actual Swapping //possible in local only //and not by outside methods
        int temp = num1;
        num1 = num2;
        num2 = temp;
        System.out.println("But now num1 is "+num1);
        System.out.println("But now num2 is "+num2);
        
        sc.close();
    }

    // Defining a method
    static void greet(String name){
        System.out.printf("Hola %s", name);
        System.out.println();
    }

    /*
    static - means the greet method belongs directly to the class itself, and it can be called without creating an object
    void - is return type as we are not returning from the greet function we are just printing so we use 'void'
    greet(String name) - greet is function name, taking parameter name which is String data Type
    */

    //without static // we will need to create object
    void sayMyName(String name){
        System.out.printf("Hey %s", name);
        System.out.println();
    }

    // swap
    static void swap(int num1, int num2){
        int temp;
        temp = num1;
        num1 = num2;
        num2 = temp;
        System.out.printf("After swapping num1 is %d and num2 is %d", num1, num2);
        System.out.println();    
    }
}
