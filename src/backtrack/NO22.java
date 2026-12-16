/*22. 括号生成
https://leetcode.cn/problems/generate-parentheses/description/?envType=study-plan-v2&envId=top-100-liked

数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。

示例 1：
输入：
int n = 3;
输出：["((()))","(()())","(())()","()(())","()()()"]

示例 2：
输入：
int n = 1;
输出：["()"]

提示：
1 <= n <= 8
*/

package backtrack;

import java.util.ArrayList;
import java.util.List;

public class NO22 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 3;
        List<String> result = solution.generateParenthesis(n);
        System.out.println(result);
    }
    static class Solution {
        public List<String> generateParenthesis(int n) {
            int left = n - 1;
            int right = n;
            List<String> result = new ArrayList<>();
            String output = "(";
            backtrack(result, output, left, right);
            return result;
        }
        private void backtrack(List<String> result, String output, int left, int right) {
            if (left == 0 && right == 0) {
                result.add(output);
                return;
            }
            if (left > 0) {
                backtrack(result, output + "(", left - 1, right);
            }
            if (right > left) {
                backtrack(result, output + ")", left, right - 1);
            }
        }
    }
}
