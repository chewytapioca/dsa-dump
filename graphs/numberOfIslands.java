class Solution {
    public int numIslands(char[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0){
            return 0;
        }

        int row = grid.length;
        int col = grid[0].length;
        int count = 0; // number of islands found so far, problem will probably have "delivery partners"

        for(int i = 0; i < row; i++){ // traverse each row
            for(int j = 0; j < col; j++){ // traverse each column in said row 
                if(grid[i][j] == '1'){
                    count++; // 1 land,
                    dfs(grid, i, j); // SINK so we dont see again >:) 
                }
            }
        }
        
        return count; // return numb of islands
    }

    // every connected '1' is turned into 0, flooding basically 
    private void dfs(char[][] grid, int i, int j){
        if(i < 0 || j < 0 || i >= grid.length ||  // base case
            // stop if off grid, stop if been visited (which is not 1), or stop if it's water (0) 
           j >= grid[0].length || grid[i][j] != '1'){ // 
            return; 
        }

        grid[i][j] = '0'; // mark visited as 0! 

        // visit each neighbor
        dfs(grid, i + 1, j);  // down
        dfs(grid, i - 1, j); // up
        dfs(grid, i, j + 1); // right
        dfs(grid, i, j - 1); // left 
    }
}
// Time complexity = O(n), Space complexity = O(n); 