
import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] arr = {1, 2, -3, 3, -1};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        boolean found = false;

        map.put(0, 1);

        for (int x : arr) {

            sum += x;

            if (map.containsKey(sum)) {
                found = true;
                break;
            }

            map.put(sum, 1);
        }

        System.out.println(found ?
            "Zero sum subarray exists" :
            "No zero sum subarray");
    }
}
