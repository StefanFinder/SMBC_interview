import java.util.*;

public class mock2 {
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        public TreeNode(int val){
            this.val = val;
        }
    }
    static TreeMap<Integer, List<int[]>> treeMap;
    private static List<Integer> findCloumn(TreeNode root){
        treeMap = new TreeMap<>();
        findhelper(root, 0, 0);
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;
        for(int key: treeMap.keySet()){
            List<int[]> cur = treeMap.get(key);
            Collections.sort(cur, (a, b) -> a[0] - b[0]);
            for(int[] num: cur) {
                res.add(num[1]);
            }
        }
        return res;
    }

    private static void findhelper(TreeNode root, int row, int col){
        if(!treeMap.containsKey(col)) treeMap.put(col, new ArrayList<>());
        treeMap.get(col).add(new int[]{row, root.val});

        if(root.left != null) findhelper(root.left, row + 1, col - 1);
        if(root.right != null) findhelper(root.right, row + 1, col + 1);
    }


    public static void main(String[] args) {
        TreeNode node = new TreeNode(1);
        TreeNode node3 = new TreeNode(3);
        TreeNode node5 = new TreeNode(5);
        TreeNode node4 = new TreeNode(4);
        TreeNode node6 = new TreeNode(6);
        TreeNode node9 = new TreeNode(9);
        TreeNode node2 = new TreeNode(2);
        TreeNode node8 = new TreeNode(8);
        TreeNode node0 = new TreeNode(0);
        TreeNode node7 = new TreeNode(7);

        node.left = node3;
        node.right = node5;

        node3.left = node4;
        node3.right = node6;

        node4.right = node2;

        node2.left = node0;
        node2.right = node7;

        node5.right = node9;
        node9.left = node8;

        List<Integer> res = findCloumn(node);

        for(int num: res){
            System.out.print(num);
        }
    }
}
