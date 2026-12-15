class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='.';
            }
        }
        solve(0,board,ans,n);
        return ans;
    }
    public void solve(int row,char[][] board,List<List<String>> ans,int n)
    {
        if(row==n)
        {
            List<String> current=new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                current.add(new String(board[i]));
            }
            ans.add(current);
        }
        for(int i=0;i<n;i++)
        {
            if(isSafe(board,row,i,n))
            {
                board[row][i]='Q';
                solve(row+1,board,ans,n);
                board[row][i]='.';
            }
        }
    }
    public boolean isSafe(char[][] board,int r,int c,int n)
    {
        for(int i=r-1;i>=0;i--)
        {
            if(board[i][c]=='Q')
                return false;
        }
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--)
        {
            if(board[i][j]=='Q')
                return false;
        }
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++)
        {
            if(board[i][j]=='Q')
                return false;
        } 
        return true;  
    }
}