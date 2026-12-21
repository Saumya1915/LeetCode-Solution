class Solution {
    public void solve(List<List<Integer>>ans, List<Integer> list, int index, int[] nums){
        if(index>=nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        //include
        list.add(nums[index]);
        solve(ans,list,index+1,nums);
        list.remove(list.size()-1);



        //not included
        solve(ans,list,index+1,nums);



    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        solve(ans,list,0,nums);
        return ans;
        
    }
}