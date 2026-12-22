
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int sRow = 0, eRow = m - 1;
        int sCol = 0, eCol = n - 1;

        ArrayList<Integer> list = new ArrayList<>();

        while (sRow <= eRow && sCol <= eCol) {

            // TOP
            for (int j = sCol; j <= eCol; j++) {
                list.add(matrix[sRow][j]);
            }
            sRow++;

            // RIGHT
            for (int i = sRow; i <= eRow; i++) {
                list.add(matrix[i][eCol]);
            }
            eCol--;

            // BOTTOM
            if (sRow <= eRow) {
                for (int j = eCol; j >= sCol; j--) {
                    list.add(matrix[eRow][j]);
                }
                eRow--;
            }

            // LEFT
            if (sCol <= eCol) {
                for (int i = eRow; i >= sRow; i--) {
                    list.add(matrix[i][sCol]);
                }
                sCol++;
            }
        }

        return list;
    }
}
