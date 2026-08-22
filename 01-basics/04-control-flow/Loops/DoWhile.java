public class DoWhile {
    public static void main(String[] args) {
        // DO While Loop: runs atleast for one time
        int i = 1; // if we do i = 6 making condition false it still will print Hi + i which is Hi 6 
        do{
            System.out.println("Hi "+ i);
            i++;
        } while (i<=5);
    }
}
