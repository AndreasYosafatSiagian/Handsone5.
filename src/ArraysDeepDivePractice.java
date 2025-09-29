import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Array 2D 3x4
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        displayMatrix(matrix);

        // Latihan 2: Papan catur 3x3
        String[][] papan = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        papan[0][0] = "X"; papan[1][1] = "X"; papan[2][2] = "X";
        papan[0][2] = "O"; papan[1][0] = "O"; papan[2][1] = "O";
        for (String[] row : papan) {
            for (String col : row) {
                System.out.print(col + " ");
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

        int counter = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = counter++;
            }
        }

        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (" + jagged[i].length + " elemen): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};
        System.out.println("Penjumlahan Matriks:");
        displayMatrix(addMatrices(m1, m2));

        System.out.println("Perkalian dengan scalar 2:");
        displayMatrix(multiplyByScalar(m1, 2));

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Asli: " + Arrays.toString(numbers));

        int[] sorted = sortArray(numbers.clone());
        System.out.println("Sorted: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(sorted.clone());
        System.out.println("Reversed: " + Arrays.toString(reversed));

        int[] minmax = findMinMax(numbers);
        System.out.println("Min: " + minmax[0] + ", Max: " + minmax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Asli: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));

        int idx = Arrays.binarySearch(data, 8);
        System.out.println("Index dari 8: " + idx);

        Arrays.fill(data, 7);
        System.out.println("Setelah fill 7: " + Arrays.toString(data));

        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy ukuran 10: " + Arrays.toString(copy));

        System.out.println("Equals? " + Arrays.equals(data, copy));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] array3D = new int[2][3][4];
        int val = 1;
        for (int i = 0; i < array3D.length; i++) {
            for (int j = 0; j < array3D[i].length; j++) {
                for (int k = 0; k < array3D[i][j].length; k++) {
                    array3D[i][j][k] = val++;
                }
            }
        }

        for (int i = 0; i < array3D.length; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < array3D[i].length; j++) {
                System.out.println(Arrays.toString(array3D[i][j]));
            }
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] nilai = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(nilai, 60, 100);

        System.out.printf("%-10s", "Nama");
        for (String mk : mataKuliah) {
            System.out.printf("%-10s", mk);
        }
        System.out.printf("%-10s\n", "Rata-rata");

        double tertinggi = 0;
        String juara = "";

        for (int i = 0; i < nilai.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            double avg = calculateAverage(nilai[i]);
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.printf("%-10d", nilai[i][j]);
            }
            System.out.printf("%-10.2f\n", avg);

            if (avg > tertinggi) {
                tertinggi = avg;
                juara = namaMahasiswa[i];
            }
        }
        System.out.println("Mahasiswa terbaik: " + juara + " (" + tertinggi + ")");

    }

    // ===== IMPLEMENTASI METHODS =====
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int[][] result = new int[matrix1.length][matrix1[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int[][] result = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    public static int[] sortArray(int[] arr) {
        Arrays.sort(arr);
        return arr;
    }

    public static int[] reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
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
            System.out.println(Arrays.toString(row));
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int val : values) sum += val;
        return (double) sum / values.length;
    }
}

