class Solution {
    public void solve(List<List<Integer>>ans, List<Integer>list, int k, int n,int index)
    {
        if(index>9 && list.size()==k && n==0 )
        {
            ans.add(new ArrayList<>(list));
            return;
        }

        if(n==0 && list.size()==k){
            ans.add(new ArrayList<>(list));
            return;
        }

        if(index>9){
            return;
        }

        //include
        list.add(index);
        solve(ans,list,k,n-index,index+1);
        list.remove(list.size()-1);

        solve(ans,list,k,n,index+1);

    }
    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>>ans=new ArrayList<>();

        List<Integer>list=new ArrayList<>();

        solve(ans,list,k,n,1);

        return ans;

        
    }
}