import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1
        int[][] matrix = new int[3][4];
        int val = 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = val++;
            }
        }
        displayMatrix(matrix);

        // Latihan 2: papan catur 3x3
        String[][] board = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        board[0][0] = "X"; board[1][1] = "X"; board[2][2] = "X";
        board[0][2] = "O"; board[1][0] = "O"; board[2][1] = "O";

        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        val = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = val++;
            }
        }

        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Row " + i + " (length " + jagged[i].length + "): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};

        int[][] sum = addMatrices(m1, m2);
        System.out.println("Penjumlahan matriks:");
        displayMatrix(sum);

        int[][] scaled = multiplyByScalar(m1, 2);
        System.out.println("Perkalian dengan scalar 2:");
        displayMatrix(scaled);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original: " + Arrays.toString(numbers));
        int[] sorted = sortArray(numbers);
        System.out.println("Sorted: " + Arrays.toString(sorted));
        int[] reversed = reverseArray(sorted);
        System.out.println("Reversed: " + Arrays.toString(reversed));
        int[] minMax = findMinMax(numbers);
        System.out.println("Min = " + minMax[0] + ", Max = " + minMax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("toString: " + Arrays.toString(data));
        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));
        System.out.println("Binary search 8: index " + Arrays.binarySearch(data, 8));
        Arrays.fill(data, 7);
        System.out.println("After fill: " + Arrays.toString(data));
        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy with size 10: " + Arrays.toString(copy));
        System.out.println("Equals? " + Arrays.equals(data, copy));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] cube = new int[2][3][4];
        val = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = val++;
                }
            }
        }

        for (int i = 0; i < cube.length; i++) {
            System.out.println("Matrix ke-" + i + ":");
            displayMatrix(cube[i]);
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] grades = new int[5][4];
        fillRandomGrades(grades, 60, 100);

        System.out.println("Tabel Nilai:");
        System.out.printf("%-10s", "Nama");
        for (String mk : mataKuliah) {
            System.out.printf("%-10s", mk);
        }
        System.out.printf("%-10s\n", "Rata2");

        double[] rataMK = new double[mataKuliah.length];
        double maxAvg = -1;
        String bestStudent = "";

        for (int i = 0; i < grades.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            double avg = calculateAverage(grades[i]);
            for (int j = 0; j < grades[i].length; j++) {
                System.out.printf("%-10d", grades[i][j]);
                rataMK[j] += grades[i][j];
            }
            System.out.printf("%-10.2f\n", avg);
            if (avg > maxAvg) {
                maxAvg = avg;
                bestStudent = namaMahasiswa[i];
            }
        }

        System.out.printf("%-10s", "Rata2MK");
        for (int j = 0; j < rataMK.length; j++) {
            rataMK[j] /= grades.length;
            System.out.printf("%-10.2f", rataMK[j]);
        }
        System.out.println();
        System.out.println("Mahasiswa terbaik: " + bestStudent + " dengan rata2 " + maxAvg);

        // ===== GAME TIC TAC TOE (LATIHAN OPSIONAL) =====
        System.out.println("\n=== GAME TIC-TAC-TOE ===");
        char[][] ttt = new char[3][3];
        for (char[] row : ttt) Arrays.fill(row, '-');
        ttt[0][0] = 'X'; ttt[1][1] = 'X'; ttt[2][2] = 'X';
        ttt[0][2] = 'O'; ttt[1][0] = 'O'; ttt[2][1] = 'O';

        printBoard(ttt);
        System.out.println("Pemenang: " + checkWinner(ttt));
    }

    // ===== IMPLEMENTASI METHODS =====

    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length, cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = matrix1[i][j] + matrix2[i][j];
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int[][] result = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[i].length; j++)
                result[i][j] = matrix[i][j] * scalar;
        return result;
    }

    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    public static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++)
            for (int j = 0; j < grades[i].length; j++)
                grades[i][j] = rand.nextInt(max - min + 1) + min;
    }

    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int v : values) sum += v;
        return (double) sum / values.length;
    }

    // Tambahan untuk Tic-Tac-Toe
    public static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    public static String checkWinner(char[][] board) {
        // cek baris & kolom
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '-' && board[i][0] == board[i][1] && board[i][1] == board[i][2])
                return board[i][0] + " menang";
            if (board[0][i] != '-' && board[0][i] == board[1][i] && board[1][i] == board[2][i])
                return board[0][i] + " menang";
        }
        // cek diagonal
        if (board[0][0] != '-' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return board[0][0] + " menang";
        if (board[0][2] != '-' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return board[0][2] + " menang";
        return "Belum ada pemenang";
    }
}
