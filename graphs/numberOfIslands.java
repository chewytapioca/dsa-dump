package graphs;

import java.util.*;

public class numberOfIslands {
    public int numIslands(char[][] grid) {
        int islands = 0; 
        Set<Integer> visited = new HashSet<>(); 
        int cols = grid[0].length;
        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[0].length;col++) {
               int cell = row * cols + col ;
               if(grid[row][col] == '1' && !visited.contains(cell)) {
                islands++; 
                bfs(grid, row, col, visited); 
               }
            }
        }
        return islands; 
    }
    
    private void bfs(char[][] grid, int startRow, int startCol, Set<Integer> visited) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<Integer> queue = new LinkedList<>();

        int start = startRow * cols + startCol;
        visited.add(start);
        queue.add(start);

        int[][] neighbors = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        while (!queue.isEmpty()) {
            int cell = queue.remove();
            int row = cell / cols;
            int col = cell % cols;

            for (int[] neighbor : neighbors) {
                int nextRow = row + neighbor[0];
                int nextCol = col + neighbor[1];

                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols) {
                    int nextCell = nextRow * cols + nextCol;

                    if (grid[nextRow][nextCol] == '1' && !visited.contains(nextCell)) {
                        visited.add(nextCell);
                        queue.add(nextCell);
                    }
                }
            }
        }
    }


}
