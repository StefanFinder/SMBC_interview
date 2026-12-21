public class Main {

    private static boolean find(int[][] arr, int target){
        if(arr[0][0] > target) return false;
        int m = arr.length, n = arr[0].length;

        int i = 0, j = 0;
        while(i < m && j < n){
            if(arr[i][j] == target) return true;
            else if(arr[i][j] < target){
                // first check if we could go down or not
                if(i == m - 1 || arr[i + 1][j] > target) j++;
                else{
                    i++;
                }
            }
            else{
                i--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3, 4, 5}, {3, 4, 5, 7, 8}, {6, 7, 8, 9, 10}, {9, 11, 12, 20, 30}};
        System.out.println(find(m, 7) == true);
        System.out.println(find(m, 13) == false);
        System.out.println(find(m, 30) == true);
        System.out.println(find(m, 11) == true);
        System.out.println(find(m, 40) == false);
    }
}

// time: O(m + n)
// space: O(1)