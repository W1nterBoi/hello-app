public class uc5 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder message = new StringBuilder("Hello, ");
            for (String name : args) {
                message.append(name).append(", ");
            }
            message.delete(message.length() - 2, message.length());
            message.append("!");
            System.out.println(message.toString());
        }
    }
}