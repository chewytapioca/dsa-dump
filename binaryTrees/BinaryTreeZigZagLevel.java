package binaryTrees;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
// Binary Tree and BFS (check every neighbor); 

public class BinaryTreeZigZagLevel {

    
    public class TreeNode {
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
 
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // BFS is each layer
        List<List<Integer>> result = new ArrayList<>(); 
        Queue<TreeNode> queue = new LinkedList<>(); 
        if(root == null) {
            return result; 
        }
        queue.add(root); 
        while(!queue.isEmpty()) {
            int layerSize = queue.size(); 
            List<Integer> currentLevel = new ArrayList<>();
            for(int i = 0; i < layerSize; i++) {
                TreeNode curr = queue.remove(); 
                currentLevel.add(curr.val);
                if(curr.left!= null) {
                    queue.add(curr.left);
                }
                if(curr.right != null) {
                    queue.add(curr.right);
                }
              

            }
            if(!(result.size() % 2 == 0)) {
                    Collections.reverse(currentLevel);
                    result.add(currentLevel);

            } else {
            result.add(currentLevel);

            }


        }
        return result; 
    }
}// time complexity = O(n), Space complexity = O(n); 