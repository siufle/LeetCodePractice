/*108. 将有序数组转换为二叉搜索树
https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/description/?envType=study-plan-v2&envId=top-100-liked

给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。

示例 1：
输入：
int[] nums = new int[]{-10, -3, 0, 5, 9};
输出：[0,-3,9,-10,null,5]
解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：

示例 2：
输入：
int[] nums = new int[]{1, 3};
输出：[3,1]
解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。

提示：
1 <= nums.length <= 10^4
-10^4 <= nums[i] <= 10^4
nums 按 严格递增 顺序排列
*/

package baseDataStruct.binaryTree;

import java.util.Arrays;

public class NO108 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = new int[]{-10, -3, 0, 5, 9};
        TreeNode root = solution.sortedArrayToBST(nums);
        printTree(root);
    }

    private static void printTree(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.val + " ");
        printTree(root.left);
        printTree(root.right);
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
        public TreeNode sortedArrayToBST(int[] nums) {
            if (nums == null || nums.length == 0) {
                return null;
            }
            int mid = nums.length / 2;
            TreeNode root = new TreeNode(nums[mid]);
            int[] leftArray = Arrays.copyOf(nums, mid);
            int[] rightArray = Arrays.copyOfRange(nums, mid + 1, nums.length);
            root.left = sortedArrayToBST(leftArray);
            root.right = sortedArrayToBST(rightArray);
            return root;
        }
    }
}
