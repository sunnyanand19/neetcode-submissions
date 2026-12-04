class Solution {
    private List<String> res = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        StringBuilder curr = new StringBuilder();
        int open = 0;
        int close = 0;
        backtrack(n, open, close, curr);
        return res;
    }

    private void backtrack(int n, int open, int close, StringBuilder curr){
        if(curr.length() == 2*n){
            res.add(curr.toString());
            return;
        }
        if(open < n){
            curr.append("(");
            backtrack(n, open + 1, close, curr);
            curr.deleteCharAt(curr.length() - 1);
        }
        if(close < open){
            curr.append(")");
            backtrack(n, open, close + 1, curr);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}