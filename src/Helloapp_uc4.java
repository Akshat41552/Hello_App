public class Helloapp_uc4 {
    public static void main(String[] args) {

        // If no names provided → default
        if (args.length == 0) {
            System.out.println("Hello World");
            return;
        }

        // Loop through all names
        for (int i = 0; i < args.length; i++) {
            System.out.println("Hello " + args[i]);
        }
    }
}