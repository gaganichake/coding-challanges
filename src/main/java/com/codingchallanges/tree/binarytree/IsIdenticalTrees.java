package com.codingchallanges.tree.binarytree;

import static java.lang.System.Logger.Level.INFO;

/*
 * https://www.geeksforgeeks.org/write-c-code-to-determine-if-two-trees-are-identical/
 * 
 * Also see boolean isTreeSymmetric(TreeNode t)
 */
public class IsIdenticalTrees {
	private static final System.Logger LOGGER = System.getLogger(IsIdenticalTrees.class.getName());

	public static boolean isIdenticalTrees(TreeNode<Integer> a, TreeNode<Integer> b) {

        return (a == null && b == null)
                || a != null && b != null && a.value == b.value
                && isIdenticalTrees(a.left, b.left) && isIdenticalTrees(a.right, b.right);
	}
	public static void main(String[] args) {
		
		TreeNode<Integer> root1 = new TreeNode<>(1);
        root1.left = new TreeNode<>(2);
        root1.right = new TreeNode<>(3);
        root1.left.left = new TreeNode<>(4);
        root1.left.right = new TreeNode<>(5);
  
        TreeNode<Integer> root2 = new TreeNode<>(1);
        root2.left = new TreeNode<>(2);
        root2.right = new TreeNode<>(3);
        root2.left.left = new TreeNode<>(4);
        root2.left.right = new TreeNode<>(5);
  
        if (isIdenticalTrees(root1, root2))
            LOGGER.log(INFO, "Both trees are identical");
        else
            LOGGER.log(INFO, "Trees are not identical");

	}

}
