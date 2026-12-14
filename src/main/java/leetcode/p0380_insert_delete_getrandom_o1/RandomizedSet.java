package leetcode.p0380_insert_delete_getrandom_o1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * 思路：动态数组 + 哈希表，各取所长。
 *
 *   - ArrayList：元素挤在 [0, size) 连续存放，getRandom 随机一个下标即可，O(1) 且等概率。
 *   - HashMap 值 -> 下标：O(1) 判断是否存在、找到元素在数组里的位置。
 *
 * insert：新元素放在数组末尾，下标 = 插入前的 size，再写进哈希表。
 * remove：数组中间删除是 O(n)，但题目不要求顺序，所以用"最后一个元素填坑"：
 *   1. 从哈希表拿到 val 的下标 index。
 *   2. 把最后一个元素 last 放到 index，并更新哈希表里 last 的下标。
 *   3. 删除数组最后一个位置（O(1)），再把 val 从哈希表删掉。
 *   步骤 2 必须在删除 val 之前：当 val 本身就是 last 时，先 put 再 remove，最后 val 才不会残留。
 *
 * 不用"标记删除"：会在数组里留下空洞，getRandom 可能随机到空位，不再是 O(1)。
 *
 * 所有操作平均 O(1)。
 */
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
