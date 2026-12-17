/*131. 分割回文串
https://leetcode.cn/problems/palindrome-partitioning/description/?envType=study-plan-v2&envId=top-100-liked

给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。

示例 1：
输入：
String s = "aab";
输出：[["a","a","b"],["aa","b"]]

示例 2：
输入：
String s = "a";
输出：[["a"]]

提示：
1 <= s.length <= 16
s 仅由小写英文字母组成
*/

package backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NO131 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "aab";
        List<List<String>> result = solution.partition(s);
        System.out.println(result);
    }
    static class Solution {
        boolean[][] f;
        List<List<String>> ans = new ArrayList<>();
        List<String> output = new ArrayList<>();
        public List<List<String>> partition(String s) {
            int n = s.length();
            f = new boolean[n][n];
            for (int i = 0; i < n; ++i) {
                Arrays.fill(f[i], true);
            }
            for (int i = n - 1; i >= 0; --i) {
                for (int j = i + 1; j < n; ++j) {
                    f[i][j] = (s.charAt(i) == s.charAt(j)) && f[i + 1][j - 1];
                }
            }
            dfs(s, 0);
            return ans;
        }
        private void dfs(String s, int i) {
            int n = s.length();
            if (i == n) {
                ans.add(new ArrayList<>(output));
                return;
            }
            for (int j = i; j < n; ++j) {
                if (f[i][j]) {
                    output.add(s.substring(i, j + 1));
                    dfs(s, j + 1);
                    output.remove(output.size() - 1);
                }
            }
        }
    }
}
