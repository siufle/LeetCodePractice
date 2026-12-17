/*51. N皇后
https://leetcode.cn/problems/n-queens/description/?envType=study-plan-v2&envId=top-100-liked

按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。
n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。
给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。
每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。

示例 1：
输入：
int n = 4;
输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
解释：如上图所示，4 皇后问题存在两个不同的解法。

示例 2：
输入：
int n = 1;
输出：[["Q"]]

提示：
1 <= n <= 9
*/

package backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NO51 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 4;
        List<List<String>> res = solution.solveNQueens(n);
        for (List<String> list : res)
            System.out.println(list);
    }
    static class Solution {
        public List<List<String>> solveNQueens(int n) {
            int[][] dir = {{1, 0}, {1, 1}, {1, -1}};
            List<List<String>> res = new ArrayList<>();
            char[][] output = new char[n][n];
            int[][] available = new int[n][n];
            for (int[] b : available) {
                Arrays.fill(b, 0);
            }
            for (char[] c : output) {
                Arrays.fill(c, '.');
            }
            backtrack(res, output, available, 0, n, dir);
            return res;
        }
        private void backtrack(List<List<String>> res, char[][] output, int[][] available, int row, int n, int[][] dir) {
            if (row == n) {
                List<String> list = new ArrayList<>();
                for (char[] c : output) {
                    list.add(new String(c));
                }
                res.add(list);
                return;
            }
            for (int col = 0; col < n; col++) {
                if (available[row][col] == 0) {
                    output[row][col] = 'Q';
                    changeAva(available, row, col, n, true, dir);
                    backtrack(res, output, available, row + 1, n, dir);
                    output[row][col] = '.';
                    changeAva(available, row, col, n, false, dir);
                    }
                }
            }
        private void changeAva(int[][] available, int row, int col, int n, boolean add, int[][] dir) {
            for (int i = 0; i < dir.length; i++) {
                int dx = dir[i][0];
                int dy = dir[i][1];
                int x = row + dx;
                int y = col + dy;
                while (x < n && y < n && x >= 0 && y >= 0) {
                    if (add) available[x][y] += 1;
                    else available[x][y] -= 1;
                    x += dx;
                    y += dy;
                }
            }
        }
    }
}
