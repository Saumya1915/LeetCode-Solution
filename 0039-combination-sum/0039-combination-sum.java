class Solution {
    public void solve( List<List<Integer>>ans, List<Integer>list, int target, int[] candidates,int index ){
        if(target<0){
            return;
        }
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(index>=candidates.length){
            return;
        }

        list.add(candidates[index]);
        solve(ans,list,target-candidates[index],candidates,index);
        list.remove(list.size()-1);
        solve(ans,list,target,candidates,index+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        solve(ans,list,target,candidates,0);
        return ans;
        
    }
}