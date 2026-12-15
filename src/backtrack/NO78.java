/*78. 子集
https://leetcode.cn/problems/subsets/description/?envType=study-plan-v2&envId=top-100-liked

给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。
解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。

示例 1：
输入：
int[] nums = new int[]{1, 2, 3};
输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

示例 2：
输入：
int[] nums = new int[]{0};
输出：[[],[0]]

提示：
1 <= nums.length <= 10
-10 <= nums[i] <= 10
nums 中的所有元素 互不相同
*/

package backtrack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NO78 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = new int[]{1, 2, 3};
        List<List<Integer>> result = solution.subsets(nums);
        for (List<Integer> subset : result)
            System.out.println(subset);
    }
    static class Solution {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> t = new ArrayList<>();
        public List<List<Integer>> subsets(int[] nums) {
            int n = nums.length;
            for (int mask = 0; mask < (1 << n); mask++) {
                t.clear();
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        t.add(nums[i]);
                    }
                }
                res.add(new ArrayList<>(t));
            }
            return res;
        }
    }
}
