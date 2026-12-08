class Solution {
    public void setZeroes(int[][] matrix) {

        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();

        // Step 1: Find all original zeros
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {

                if(matrix[i][j] == 0) {
                    rows.add(i);
                    cols.add(j);
                }
            }
        }

        // Step 2: Make corresponding rows zero
        for(int i : rows) {
            for(int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = 0;
            }
        }

        // Step 3: Make corresponding columns zero
        for(int j : cols) {
            for(int i = 0; i < matrix.length; i++) {
                matrix[i][j] = 0;
            }
        }
    }
}
