public class UserInputApp {
    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "Guest";
        System.out.println("Hello, " + name + "! Welcome to Jenkins build.");
    }
}
