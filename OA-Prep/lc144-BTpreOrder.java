class Solution {

    public void pre(TreeNode root, List<Integer> ans) {

        if (root == null) return;
        ans.add(root.val);
        pre(root.left, ans);
        pre(root.right, ans);

    }
    public List<Integer> preorderTraversal(TreeNode root) {
        
        ArrayList<Integer> ans = new ArrayList<>();

        pre(root, ans);
        return ans;
    }
}
