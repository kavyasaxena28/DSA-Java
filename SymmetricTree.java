class Solution {
    public boolean isSymmetric(TreeNode root) {
        return fun(root.left, root.right);
    }
        boolean fun(TreeNode p, TreeNode q) {
            if(p==null && q == null) return true;
        if(p==null || q == null) return false;
        if(p.val != q.val) return false;

        boolean r1= fun(p.left, q.right);
        boolean r2 = fun(p.right, q.left);
        if(r1 == true && r2 == true){
            return true;
        }else{
            return false;
        }
        
    }
}
