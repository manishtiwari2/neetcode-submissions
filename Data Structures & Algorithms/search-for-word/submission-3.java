

class Solution {
    static int[][] dirs = {{0,1}, {0,-1}, {1,0}, {-1, 0}};
    static int m;
    static int n;
    
    public boolean exist(char[][] board, String word) {
        // Write your code here
        m = board.length;
        n = board[0].length;
        
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(board[i][j] == word.charAt(0)) {
                    if(solve(1, board, i,j, word)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    static boolean solve(int idx, char[][] board, int r, int c, String word) {
        if(idx == word.length()){
            return true;
        }
        char temp = board[r][c];
        board[r][c] = '#';
        
        for(int[] dir : dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            
            if(nr < 0 || nc < 0 || nr >= m || nc >= n || board[nr][nc] == '#') {
                continue;
            }
            if(board[nr][nc] != word.charAt(idx)) {
                continue;
            }
            if(solve(idx+1, board, nr, nc, word)) {
                board[r][c] = temp;
                return true;
            }
        }
        board[r][c] = temp;
        
        return false;
    }
}