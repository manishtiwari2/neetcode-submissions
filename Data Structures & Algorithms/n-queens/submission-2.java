
class Solution {
    static List<List<String>> ans;
    static int n;
    static boolean[] cols;
    static boolean[] diag1;
    static boolean[] diag2;
    
    
    public List<List<String>> solveNQueens(int n) {
        // Write your code here
        ans = new ArrayList<>();
        this.n = n;
        cols = new boolean[n];
        diag1 = new boolean[2*n-1];
        diag2 = new boolean[2*n-1];
        
        char[][] board = new char[n][n];
        for(char[] row : board) {
            Arrays.fill(row, '.');
        }
        
        solve(0, board);
        return ans;
    }
    static void solve(int row, char[][] board){
        if(row == n) {
            ans.add(makeBoard(board));
            return;
        }
        for(int col = 0; col < n; col++) {
            int d1 = row + col;
            int d2 = row - col + n - 1;
            
            if(cols[col] || diag1[d1] || diag2[d2]) {
                continue;
            }
            
            board[row][col] = 'Q';
            cols[col] = true;
            diag1[d1] = true;
            diag2[d2] = true;
            
            solve(row + 1, board);
            
            board[row][col] = '.';
            cols[col] = false;
            diag1[d1] = false;
            diag2[d2] = false;
        }
    }
    static List<String> makeBoard(char[][] board) {
        List<String> ans = new ArrayList<>();
        for(char[] row : board) {
            ans.add(new String(row));
        }
        return ans;
    }
}