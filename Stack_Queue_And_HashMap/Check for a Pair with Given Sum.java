
import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashSet<Integer> set = new HashSet<>();

        for (int x : arr) {

            int complement = target - x;

            if (set.contains(complement)) {
                System.out.println("Pair exists: " +
                    complement + ", " + x);
                return;
            }

            set.add(x);
        }

        System.out.println("Pair not found");
    }
}
