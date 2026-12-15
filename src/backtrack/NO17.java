/*17. 电话号码的字母组合
https://leetcode.cn/problems/letter-combinations-of-a-phone-number/description/?envType=study-plan-v2&envId=top-100-liked

给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。
给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。

示例 1：
输入：
String digits = "23";
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]

示例 2：
输入：
String digits = "2";
输出：["a","b","c"]

提示：
1 <= digits.length <= 4
digits[i] 是范围 ['2', '9'] 的一个数字。
*/

package backtrack;

import java.util.ArrayList;
import java.util.List;

public class NO17 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String digits = "23";
        List<String> result = solution.letterCombinations(digits);
        System.out.println(result);
    }
    static class Solution {
        List<List<Character>> phone = new ArrayList<>() {{
            add(List.of('a', 'b', 'c'));
            add(List.of('d', 'e', 'f'));
            add(List.of('g', 'h', 'i'));
            add(List.of('j', 'k', 'l'));
            add(List.of('m', 'n', 'o'));
            add(List.of('p', 'q', 'r', 's'));
            add(List.of('t', 'u', 'v'));
            add(List.of('w', 'x', 'y', 'z'));
        }};
        public List<String> letterCombinations(String digits) {
            if (digits.isEmpty()) return List.of();
            List<String> ans = new ArrayList<>();
            backtrack(digits, 0, "", ans);
            return ans;
        }
        private void backtrack(String digits, int index, String path, List<String> ans) {
            if (index == digits.length()) {
                ans.add(path);
                return;
            }
            for (char c : phone.get(digits.charAt(index) - '2')) {
                backtrack(digits, index + 1, path + c, ans);
            }
        }
    }
}
