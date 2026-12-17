class Solution {
    public void recursion(int[] candidates,int idx,int t,List<Integer> ds,List<List<Integer>> ans){
        if(t==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=idx;i<candidates.length;i++){
            if(i>idx && candidates[i]==candidates[i-1]) continue;
            if(t<candidates[i]) break;
            ds.add(candidates[i]);
            recursion(candidates,i+1,t-candidates[i],ds,ans);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        
        recursion(candidates,0,target,ds,ans);
        return ans;
    }
}