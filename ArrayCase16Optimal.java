import java.util.HashSet;
import java.util.Set;

public class ArrayCase16Optimal {
    public static void main(String[] args) {
        int num[] = {4, 8, 12, 16};
        int target = 20;

        Set<Integer> seen = new HashSet<>();

        System.out.println("Pairs with sum " + target + ":");

        for (int element : num) {
            int complement = target - element;

            if (seen.contains(complement)) {
                System.out.println("(" + complement + ", " + element + ")");
            }

            seen.add(element);
        }
    }
}