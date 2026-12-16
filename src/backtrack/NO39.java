/*39. 组合总和
https://leetcode.cn/problems/combination-sum/description/?envType=study-plan-v2&envId=top-100-liked

给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，
找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。
candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。
对于给定的输入，保证和为 target 的不同组合数少于 150 个。

示例 1：
输入：
int[] candidates = new int[]{2, 3, 6, 7};
int target = 7;
输出：[[2,2,3],[7]]
解释：
2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
7 也是一个候选， 7 = 7 。
仅有这两种组合。

示例 2：
输入:
int[] candidates = new int[]{2, 3, 5};
int target = 8;
输出: [[2,2,2,2],[2,3,3],[3,5]]

示例 3：
输入:
int[] candidates = new int[]{2};
int target = 1;
输出: []

提示：
1 <= candidates.length <= 30
2 <= candidates[i] <= 40
candidates 的所有元素 互不相同
1 <= target <= 40
*/

package backtrack;

import java.util.ArrayList;
import java.util.List;

public class NO39 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] candidates = new int[]{2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> result = solution.combinationSum(candidates, target);
        for (List<Integer> combination : result)
            System.out.println(combination);
    }
    static class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> res = new ArrayList<>();
            int n = candidates.length;
            for (int i = 0; i < n; i++) {
                if (candidates[i] > target) continue;
                List<Integer> temp = new ArrayList<>();
                temp.add(candidates[i]);
                backtrack(res, temp, candidates, target - candidates[i], i);
            }
            return res;
        }
        private void backtrack(List<List<Integer>> res, List<Integer> output, int[] candidates, int target, int start) {
            if (target == 0) {
                res.add(new ArrayList<>(output));
                return;
            }
            for (int i = start; i < candidates.length; i++) {
                if (candidates[i] > target) continue;
                output.add(candidates[i]);
                backtrack(res, output, candidates, target - candidates[i], i);
                output.remove(output.size() - 1);
            }
        }
    }
}
