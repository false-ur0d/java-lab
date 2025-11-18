package academy.tochkavhoda.introduction;

public class ZeroSteps4 {

    public int min(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;
        boolean found = false;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) {
                if (!found || v < min) min = v;
                found = true;
            }
        }
        return found ? min : Integer.MAX_VALUE;
    }

    public int max(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        boolean found = false;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) {
                if (!found || v > max) max = v;
                found = true;
            }
        }
        return found ? max : Integer.MIN_VALUE;
    }

    public boolean find(int[][] matrix, int value) {
        if (matrix == null) return false;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) if (v == value) return true;
        }
        return false;
    }

    public boolean isSortedDescendant(int[][] matrix) {
        if (matrix == null) return true;
        for (int[] row : matrix) {
            if (row == null || row.length <= 1) continue;
            for (int i = 1; i < row.length; i++) {
                if (!(row[i-1] > row[i])) return false;
            }
        }
        return true;
    }

    public int hasNoZeroRows(int[][] matrix) {
        if (matrix == null) return 0;
        int count = 0;
        for (int[] row : matrix) {
            if (row == null || row.length == 0) { count++; continue; }
            boolean hasZero = false;
            for (int v : row) {
                if (v == 0) { hasZero = true; break; }
            }
            if (!hasZero) count++;
        }
        return count;
    }

    public boolean hasFullZeroRow(int[][] matrix) {
        if (matrix == null) return false;
        for (int[] row : matrix) {
            if (row == null) continue;
            if (row.length == 0) continue;
            boolean allZero = true;
            for (int v : row) {
                if (v != 0) { allZero = false; break; }
            }
            if (allZero) return true;
        }
        return false;
    }

    public boolean isSymmetric(int[][] matrix) {
        if (matrix == null) return true;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) return false;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) return false;
            }
        }
        return true;
    }

    public int mainDiagonalMax(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return Integer.MIN_VALUE;
        int n = matrix.length;
        int max = Integer.MIN_VALUE;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length <= i) return Integer.MIN_VALUE;
            int v = matrix[i][i];
            if (!found || v > max) max = v;
            found = true;
        }
        return found ? max : Integer.MIN_VALUE;
    }

    public int mainDiagonalPositivesSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int n = matrix.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length <= i) continue;
            int v = matrix[i][i];
            if (v > 0) sum += v;
        }
        return sum;
    }

    public int secondaryDiagonalMax(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return Integer.MIN_VALUE;
        int n = matrix.length;
        int max = Integer.MIN_VALUE;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length < n) return Integer.MIN_VALUE;
            int v = matrix[i][n - 1 - i];
            if (!found || v > max) max = v;
            found = true;
        }
        return found ? max : Integer.MIN_VALUE;
    }

    public int secondaryDiagonalPositivesSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int n = matrix.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length < n) continue;
            int v = matrix[i][n - 1 - i];
            if (v > 0) sum += v;
        }
        return sum;
    }

    public int[][] matrixSum(int[][] matrix1, int[][] matrix2) {
        if (matrix1 == null || matrix2 == null) return new int[0][];
        int rows = matrix1.length;
        if (rows != matrix2.length) return new int[0][];
        int[][] res = new int[rows][];
        for (int i = 0; i < rows; i++) {
            int[] r1 = matrix1[i] == null ? new int[0] : matrix1[i];
            int[] r2 = matrix2[i] == null ? new int[0] : matrix2[i];
            if (r1.length != r2.length) return new int[0][];
            res[i] = new int[r1.length];
            for (int j = 0; j < r1.length; j++) {
                res[i][j] = r1[j] + r2[j];
            }
        }
        return res;
    }

    public void transpose(int[][] matrix) {
        if (matrix == null) return;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) return;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int t = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = t;
            }
        }
    }

    public void interchange(int[][] matrix) {
        if (matrix == null) return;
        int rows = matrix.length;
        if (rows % 2 != 0) return;
        for (int i = 0; i < rows; i += 2) {
            int[] tmp = matrix[i];
            matrix[i] = matrix[i+1];
            matrix[i+1] = tmp;
        }
    }

    public int[] toLinearByRow(int[][] matrix) {
        if (matrix == null) return new int[0];
        int total = 0;
        for (int[] row : matrix) if (row != null) total += row.length;
        int[] res = new int[total];
        int idx = 0;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) res[idx++] = v;
        }
        return res;
    }

    public int[] toLinearByColumn(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return new int[0];
        int n = matrix.length;
        for (int i = 0; i < n; i++) if (matrix[i] == null || matrix[i].length != n) return new int[0];
        int[] res = new int[n * n];
        int idx = 0;
        for (int col = 0; col < n; col++) {
            for (int row = 0; row < n; row++) {
                res[idx++] = matrix[row][col];
            }
        }
        return res;
    }

    public int[] toLinearByRowUpperTriangle(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return new int[0];
        int n = matrix.length;
        for (int i = 0; i < n; i++) if (matrix[i] == null || matrix[i].length != n) return new int[0];
        int total = n * (n + 1) / 2;
        int[] res = new int[total];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                res[idx++] = matrix[i][j];
            }
        }
        return res;
    }

    public int sumUntilNotFoundInRow(int[][] matrix, int barrier) {
        if (matrix == null) return 0;
        int sum = 0;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) {
                if (v == barrier) break;
                sum += v;
            }
        }
        return sum;
    }

    public int sumUntilNotFound(int[][] matrix, int barrier) {
        if (matrix == null) return 0;
        int sum = 0;
        for (int[] row : matrix) {
            if (row == null) continue;
            for (int v : row) {
                if (v == barrier) return sum;
                sum += v;
            }
        }
        return sum;
    }
}
