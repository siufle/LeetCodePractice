/*230. 二叉搜索树中第K小的元素
https://leetcode.cn/problems/kth-smallest-element-in-a-bst/description/?envType=study-plan-v2&envId=top-100-liked

给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（k 从 1 开始计数）。

示例 1
输入：root = [3,1,4,null,2], k = 1
输出：1

示例 2：
输入：root = [5,3,6,2,4,null,null,1], k = 3
输出：3

提示：
树中的节点数为 n 。
1 <= k <= n <= 10^4
0 <= Node.val <= 10^4
*/

package baseDataStruct.binaryTree;

import java.util.PriorityQueue;

public class NO230 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        System.out.println(solution.kthSmallest(root, 1));
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    static class Solution {
        public int kthSmallest(TreeNode root, int k) {
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            inOrder(root, pq);
            for (int i = 0; i < k - 1; i++) {
                pq.poll();
            }
            return pq.poll();
        }
        private static void inOrder(TreeNode root, PriorityQueue<Integer> pq) {
            if (root == null) return;
            inOrder(root.left, pq);
            pq.add(root.val);
            inOrder(root.right, pq);
        }

    }
}
