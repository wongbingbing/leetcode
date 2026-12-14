package leetcode.p0380_insert_delete_getrandom_o1;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RandomizedSetTest {

    @Test
    void example1() {
        RandomizedSet randomizedSet = new RandomizedSet();
        assertTrue(randomizedSet.insert(1));   // 插入 1 → [1]
        assertFalse(randomizedSet.remove(2));  // 2 不存在
        assertTrue(randomizedSet.insert(2));   // 插入 2 → [1, 2]
        assertTrue(Set.of(1, 2).contains(randomizedSet.getRandom())); // 随机返回 1 或 2
        assertTrue(randomizedSet.remove(1));   // 删除 1 → [2]
        assertFalse(randomizedSet.insert(2));  // 2 已存在
        assertEquals(2, randomizedSet.getRandom()); // 只剩 2
    }

    @Test
    void removeElementMovedByPreviousRemove() {
        RandomizedSet randomizedSet = new RandomizedSet();
        randomizedSet.insert(1);
        randomizedSet.insert(2);
        randomizedSet.insert(3);               // [1, 2, 3]
        assertTrue(randomizedSet.remove(1));   // 3 填到下标 0 → [3, 2]
        assertTrue(randomizedSet.remove(3));   // 删除被搬过的 3 → [2]
        assertEquals(2, randomizedSet.getRandom());
    }
}
