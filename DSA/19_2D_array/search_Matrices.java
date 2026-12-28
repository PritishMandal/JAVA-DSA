import java.util.Scanner;

public class search_Matrices {


    public static boolean search(int matrix[][], int key) {

        int n = matrix.length;
        int m = matrix[0].length;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (matrix[i][j] == key) {

                    System.out.println("Found at cell (" + i + "," + j + ")");
                    return true;
                }
            }
        }

        System.out.println("Key not found");
        return false;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int matrix[][] = new int[3][3];

        int n = matrix.length;
        int m = matrix[0].length;

        System.out.println("Enter matrix elements:");

        // Input
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter key to search:");
        int key = sc.nextInt();

        // Search
        search(matrix, key);

        sc.close();
    }
}
