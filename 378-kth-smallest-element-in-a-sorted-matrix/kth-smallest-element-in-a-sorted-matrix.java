class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[] a = new int[n*m];
        int idx = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                a[idx++] = matrix[i][j];
            }
        }
        Arrays.sort(a);
        return a[k-1];
    }
}