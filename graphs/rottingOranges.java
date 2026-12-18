import java.util.*;
public class rottingOranges {
    
    public int orangesRotting(int[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0; 
        }
        Queue<int[]> queue = new LinkedList<>(); 
        int fresh = 0;
        int minutes = 0; 
        int row = grid.length;
        int col = grid[0].length; 
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                if(grid[i][j] == 1) { // 
                    fresh++; 
                } else if(grid[i][j] == 2) {
                    queue.add(new int[] {i, j});
                }
            }
        }
        int[][] directions = {{0,1}, {0,-1}, {1, 0}, {-1, 0}}; 
        while(!queue.isEmpty() && fresh > 0) {
            int levelSize = queue.size(); 
            for(int i = 0; i < levelSize; i++) {
                int[] curr = queue.remove(); 
                int currRow = curr[0];
                int currCol = curr[1];
                for(int[] direction : directions) {
                    int newRow = currRow + direction[0]; 
                    int newCol = currCol + direction[1]; 
                    if(newRow >= 0 && newCol >= 0 && newRow < row && newCol < col) {
                        if(grid[newRow][newCol] == 1) {
                            grid[newRow][newCol] = 2;
                            fresh--; 
                            queue.add(new int[] {newRow, newCol}); 
                    }

                    }
                }
            }
            minutes++; 
        }
        if(fresh == 0) {
            return minutes;
        } else {
            return -1; 
        }
    }   
}

// Time complexity = O(n), Space complexity = O(n); 