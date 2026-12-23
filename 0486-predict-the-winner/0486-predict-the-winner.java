class Solution {
    public boolean solve(int player1,int player2,int start,int end,boolean flag,int nums[]){
        if(start>end)
        {

            if(player1>=player2){
                return true;
            }
            else{
                return false;
            }

        }

        if(flag)
        {
            return solve(player1+nums[start],player2,start+1,end,!flag,nums) || solve(player1+nums[end],player2,start,end-1,!flag,nums);
        }
        else{

            return solve(player1,player2+nums[start],start+1,end,!flag,nums) && solve(player1,player2+nums[end],start,end-1,!flag,nums);

        }
        
    }
    public boolean predictTheWinner(int[] nums) {
        return solve(0,0,0,nums.length-1,true,nums);
        
    }
}