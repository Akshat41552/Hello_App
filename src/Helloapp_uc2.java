public class Helloapp_uc2 {
    public static void main(String[] args) {
        // Check if user provided a name
        if (args.length == 0) {
            System.out.println("Please provide your name.");
            return;
        }

        String name = args[0];
        System.out.println("Hello " + name);
    }
}