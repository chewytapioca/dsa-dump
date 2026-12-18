package binaryTrees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class levelOrderBinaryTree {
    /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
                List<List<Integer>> result = new ArrayList<>(); 

        // use BFS 
        if (root == null) {
            return result; 
        }
        Queue<TreeNode> queue = new LinkedList<>(); 
        queue.add(root);

        while(!queue.isEmpty()) {
          int levelSize = queue.size(); // # of ndoes at depth
          List<Integer> currLevel = new ArrayList<>();
          for(int i = 0; i < levelSize; i++) {
            TreeNode curr = queue.remove();
            currLevel.add(curr.val); 
            if(curr.left != null) {
                queue.add(curr.left); 
            }
            if(curr.right != null) {
                queue.add(curr.right);
            }

          }
          result.add(currLevel); 
        }
        return result; 
    }
}
}
// Time complexity = O(n), Space complexity = O(n); 