class Solution {

    public void in(TreeNode root, List<Integer> ans) {

        if (root == null) return;
        in(root.left, ans);
        ans.add(root.val);
        in(root.right, ans);
        
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        
        ArrayList<Integer> ans = new ArrayList<>();

        in(root, ans);

        return ans;
    }
}
