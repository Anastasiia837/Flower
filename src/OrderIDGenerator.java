public class OrderIDGenerator {
    private static int counter = 1;

    public static String generate() {
        return "ORD" + counter++;
    }
}