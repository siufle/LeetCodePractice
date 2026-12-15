/*46. 全排列
https://leetcode.cn/problems/permutations/description/?envType=study-plan-v2&envId=top-100-liked

给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。

示例 1：
输入：
int[] nums = new int[]{1, 2, 3};
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

示例 2：
输入：
int[] nums = new int[]{0, 1};
输出：[[0,1],[1,0]]

示例 3：
输入：
int[] nums = new int[]{1};
输出：[[1]]

提示：
1 <= nums.length <= 6
-10 <= nums[i] <= 10
nums 中的所有整数 互不相同
*/

package backtrack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NO46 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = new int[]{1, 2, 3};
        List<List<Integer>> result = solution.permute(nums);
        for (List<Integer> permutation : result)
            System.out.println(permutation);
    }
    static class Solution {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            List<Integer> output = new ArrayList<>();
            for (int num : nums) {
                output.add(num);
            }
            int n = nums.length;
            backtrack(res, output, n, 0);
            return res;
        }
        private void backtrack(List<List<Integer>> res, List<Integer> output, int n, int first) {
            if (first == n) {
                res.add(new ArrayList<>(output));
            }
            for (int i = first; i < n; i++) {
                Collections.swap(output, first, i);
                backtrack(res, output, n, first + 1);
                Collections.swap(output, first, i);
            }
        }
    }
}
