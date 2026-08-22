public class WhileLoop {
    public static void main(String[] args) {
        int i = 1;
        while(i<=5){
            System.out.println("Hi"+i); // five times
            i++;
        }
        System.out.println("Bye" + i); // Bye6 as now value of i is 6 that is why it came out of loop
    }
}
