/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(t val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {  
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
if(root==null && subRoot==null){
    return true;
}

if(root==null && subRoot!=null){
return false;
}
if((subRoot!=null && root!=null )&& (isSameTree(root,subRoot))){
    return isSameTree(root.left,subRoot.left) &&isSameTree(root.right,subRoot.right);

}

if(isSubtree(root.left,subRoot)||isSubtree(root.right,subRoot))
return true;
else{
return false;}
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {

            if (p == null && q == null) {
                    return true;
                        }

                            if (p == null || q == null) {
                                    return false;
                                        }

                                            if (p.val == q.val) {
                                                    if (isSameTree(p.left, q.left) &&
                                                                isSameTree(p.right, q.right)) {
                                                                            return true;
                                                                                    }
                                                                                        }

                                                                                            return false;
                                                                                            }
    }
