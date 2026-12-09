
import java.util.*;

class Main {
    public static void main(String[] args) {

        int[] price = {100, 80, 60, 70, 60, 75, 85};

        Stack<Integer> s = new Stack<>();

        int n = price.length;
        int[] span = new int[n];

        for (int i = 0; i < n; i++) {

            while (!s.isEmpty() &&
                   price[s.peek()] <= price[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - s.peek();
            }

            s.push(i);
        }

        System.out.println(Arrays.toString(span));
    }
}
