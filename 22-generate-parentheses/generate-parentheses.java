class Solution {
    public void generate(int n,int open,int close,String s,List<String> ls) {
        if(s.length()==2*n) {
            ls.add(s);
            return;
        }
        if(open<n){
            generate(n,open+1,close,s+"(",ls);
        }
        if(close<open){
            generate(n,open,close+1,s+")",ls);
        }

    }
    public List<String> generateParenthesis(int n) {
        ArrayList<String> ls=new ArrayList<>();
        generate(n,0,0,"",ls);
        return ls;
    }
}