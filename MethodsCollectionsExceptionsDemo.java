import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MethodsCollectionsExceptionsDemo {
    // Method overloading: same method name, different parameter list.
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    // 'throws' declares that this method may pass an exception to its caller.
    static int divide(int numerator, int denominator) throws ArithmeticException {
        if (denominator == 0) {
            throw new ArithmeticException("Denominator cannot be zero.");
        }
        return numerator / denominator;
    }

    public static void main(String[] args) {
        System.out.println("Integer method overload: " + add(10, 20));
        System.out.println("Double method overload: " + add(2.5, 3.5));

        List<String> names = new ArrayList<>();
        names.add("Anu");
        names.add("Bala");
        names.add("Anu");
        System.out.println("ArrayList: " + names);

        Map<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Anu");
        studentMap.put(102, "Bala");
        System.out.println("HashMap: " + studentMap);

        Set<String> uniqueNames = new HashSet<>(names);
        System.out.println("HashSet (unique names): " + uniqueNames);

        try {
            System.out.println("Division result: " + divide(10, 2));
            System.out.println("Division result: " + divide(10, 0));
        } catch (ArithmeticException exception) {
            System.out.println("Handled exception: " + exception.getMessage());
        }
    }
}
