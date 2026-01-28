import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListSumExample {
    public static void main(String[] args) {

        List<Float> numbers = new ArrayList<>();

        // Insert 5 floating point numbers
        numbers.add(10.5f);
        numbers.add(20.0f);
        numbers.add(5.75f);
        numbers.add(3.25f);
        numbers.add(6.5f);

        float sum = 0.0f;

        // Using Iterator to calculate sum
        Iterator<Float> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            sum += iterator.next();
        }

        System.out.println("Sum of numbers: " + sum);
    }
}
