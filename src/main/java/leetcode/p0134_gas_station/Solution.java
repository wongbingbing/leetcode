package leetcode.p0134_gas_station;

/**
 * 思路：贪心，一遍扫描。
 *
 * 每站的净油量 = gas[i] - cost[i]（cost 是开到下一站要耗的油，不是钱）。
 * 扫描时维护三个变量：
 *   - start：当前猜的起点。
 *   - tank：从 start 出发到现在油箱里的油，油不够（< 0）时清零。
 *   - total：所有站净油量之和，从不清零。
 *
 * 结论一：total < 0 说明总油量不够，从哪出发都不行，返回 -1；total >= 0 则一定有解。
 *
 * 结论二：从 A 出发在某处油不够了，那 A 到失败点之间的任何一站都不可能是起点。
 *   因为从 A 能到达中间某站 B 时油量 x >= 0，从 B 空箱出发之后每一步都比从 A 出发少 x，
 *   从 A 出发都过不去的地方，从 B 出发更过不去。所以直接把 start 跳到失败点的下一站。
 *
 * 为什么扫到 n - 1 就能确定答案，不用从 start 再绕一圈验证：
 *   - 有解（total >= 0）；start 前面的站都被排除了；
 *   - start 后面的站不会比 start 更好（从 start 带着 >= 0 的油到达它们）。
 *   - 绕回开头那部分的耗油已经包含在 total 里，total >= 0 就说明够用。
 *
 * 时间 O(n)，空间 O(1)。
 */
public class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            total += (gas[i] - cost[i]);
            tank += (gas[i] - cost[i]);

            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        if (total >= 0) {
            return start;
        } else {
            return -1;
        }
    }
}
