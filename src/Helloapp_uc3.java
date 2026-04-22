public class Helloapp_uc3 {
    public static void main(String[] args) {
        String name;

        // If no argument, use default "World"
        if (args.length == 0) {
            name = "World";
        } else {
            name = args[0];
        }

        System.out.println("Hello " + name);
    }
}
