public class Helloapp_uc6 {
    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        String result = "";

        // Build string with delimiter
        for (String name : args) {
            result += name + ", ";
        }

        // Remove trailing ", "
        result = result.substring(0, result.length() - 2);

        System.out.println("Hello, " + result + "!");
    }
}