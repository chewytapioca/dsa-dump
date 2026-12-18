package binaryTrees;

public class lowestCommonAncestor {
    
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, Treenode q) {
        if(root == null || root == p || root == q) {
            return root; // base case 
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q); 
        if(left!=null && right != null) {
            return rot;
        }
        if(left != null) {
            return left;
        } else {
            return right; 
        }
    }
}
// Time complexity = O(n), Space complexity = O(n);