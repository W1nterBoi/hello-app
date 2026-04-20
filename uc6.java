public class uc6 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            String message = "";
            for (String name : args) {
                message += name + ", ";
            }
            message = message.substring(0, message.length() - 2);
            System.out.println("Hello, " + message + "!");
        }
    }
}