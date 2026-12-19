package Maxbr221.github.icompas.leet65;

public class MaximumDepthofBinaryTree {

    public int maxDepth(TreeNode root) {

        if(root == null){
            return 0;
        }
        int esquerda = maxDepth(root.left);
        int direita = maxDepth(root.right);

        return 1 + Math.max(esquerda, direita);
    }
}
