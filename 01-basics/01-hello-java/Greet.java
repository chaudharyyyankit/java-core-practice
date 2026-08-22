public class Greet {
    public static void main(String[] args) {
        // Command Line Argument
        System.out.print("Hey "); //hey
        System.out.println(args[0]); // let say you provide command line argument: Ankit so output will be :Hey Anknit"         // need to provide argument on command line otherwise it will fail because we are printing something that does not exists
        System.out.println(args[1]); // another command line argument printed on next line, needs an argument from command line
    } 
}
