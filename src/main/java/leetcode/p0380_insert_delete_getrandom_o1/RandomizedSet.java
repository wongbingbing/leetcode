package leetcode.p0380_insert_delete_getrandom_o1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class RandomizedSet {

    private final Random random = new Random();

    private ArrayList<Integer> arrayList;

    private HashMap<Integer, Integer> hashMap;

    public RandomizedSet() {
        arrayList = new ArrayList<>();
        hashMap = new HashMap<>();
    }

    public boolean insert(int val) {
        if (hashMap.containsKey(val)) {
            return false;
        }

        int index = arrayList.size();
        arrayList.add(val);
        hashMap.put(val, index);
        return true;
    }

    public boolean remove(int val) {
        if (!hashMap.containsKey(val)) {
            return false;
        }

        Integer index = hashMap.get(val);
        Integer last = arrayList.getLast();
        arrayList.set(index, last);
        hashMap.put(last, index);
        arrayList.removeLast();

        hashMap.remove(val);

        return true;
    }

    public int getRandom() {
        int nextInt = random.nextInt(arrayList.size());
        return arrayList.get(nextInt);
    }
}
