public class HelloApp {
    public static void main(String[] args) {

        // Use default "World" if no arguments, else join names
        String names = (args.length == 0) ? "World" : String.join(", ", args);

        // Display greeting
        System.out.println("Hello, " + names + "!");
    }
}