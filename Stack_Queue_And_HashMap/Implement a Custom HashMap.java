
import java.util.*;

class MyHashMap {

    LinkedList<int[]>[] buckets;

    MyHashMap() {
        buckets = new LinkedList[10];

        for (int i = 0; i < 10; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    int hash(int key) {
        return Math.floorMod(key, 10);
    }

    void put(int key, int value) {

        int index = hash(key);

        for (int[] pair : buckets[index]) {
            if (pair[0] == key) {
                pair[1] = value;
                return;
            }
        }

        buckets[index].add(new int[]{key, value});
    }

    int get(int key) {

        int index = hash(key);

        for (int[] pair : buckets[index]) {
            if (pair[0] == key) {
                return pair[1];
            }
        }

        return -1;
    }

    void remove(int key) {

        int index = hash(key);

        for (int[] pair : buckets[index]) {
            if (pair[0] == key) {
                buckets[index].remove(pair);
                return;
            }
        }
    }

    public static void main(String[] args) {

        MyHashMap map = new MyHashMap();

        map.put(101, 500);
        map.put(102, 600);

        System.out.println(map.get(101));

        map.remove(101);

        System.out.println(map.get(101));
    }
}
