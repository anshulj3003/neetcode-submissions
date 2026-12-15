class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve("",0,0,n,ans);
        return ans;

    }
    private void solve(String curr,int start,int end,int total,List<String> ans ){
        if(curr.length()==2*total){
            ans.add(curr);
            return;
        }
        if(start<total){
            solve(curr+"(",start+1,end,total,ans);
        }
        if(end<start){
            solve(curr+")",start,end+1,total,ans);
        }
    }
}
