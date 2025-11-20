import java.util.*;
public class NumericGrid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size (for NxN array): ");
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        Random r = new Random();
        System.out.println("\nGenerated 2D array:\n");
        printGrid(grid, r, -1); 
        System.out.print("\nEnter a number to highlight (even number 2–20): ");
        int x = sc.nextInt();
        int count = countValue(grid, x);
        System.out.println("\nArray with " + x + " highlighted:\n");
        printGrid(grid, r, x);
        System.out.println("Number " + x + " appeared " + count + " time(s)");
    }
    static void printGrid(int[][] grid, Random r, int highlight) {
        int n = grid.length;
        if (grid[0][0] == 0) {
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    grid[i][j] = 2 + 2 * r.nextInt(10);
        }
        System.out.print("   ");
        for (int j = 0; j < n; j++) System.out.printf("%02d ", j);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == highlight)
                    System.out.printf("[%d] ", grid[i][j]);
                else
                    System.out.printf("%02d  ", grid[i][j]);
            }
            System.out.println();
        }
    }
    static int countValue(int[][] g, int x) {
        int c = 0;
        for (int[] row : g)
            for (int v : row)
                if (v == x) c++;
        return c;
    }
}
