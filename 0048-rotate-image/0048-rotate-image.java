class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        int[][] ans = new int[n][n];

        // Step 1: Traverse original matrix
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {

                // Store elements in rotated positions
                ans[j][n - 1 - i] = matrix[i][j];
            }
        }

        // Step 2: Copy answer back to original matrix
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = ans[i][j];
            }
        }
    }
}