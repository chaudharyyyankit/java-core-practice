public class NestedWhileLoop {
    public static void main(String[] args) {
        // Nested While Loop
        // Program to print Hey 3 times for every 1 hi,  for 5 times
        int i = 1;
        while (i<=5) {
            System.out.println("Hi "+i);
            int j = 1;
            while (j<=3) {
                System.out.println("Hey "+j);
                j++;
            }
            i++;
        }
    }
}
