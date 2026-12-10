class Solution {

    public void level(TreeNode root, List<List<Integer>> ans) {
        
        if (root == null) return;

        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);

        while (!q.isEmpty()) {

            int n = q.size();

            ArrayList<Integer> l = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                
                TreeNode curr = q.poll();

                l.add(curr.val);

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }

            ans.add(l);

        }

    }
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        level(root, ans);

        return ans;
    }
}
