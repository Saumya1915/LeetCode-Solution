class Solution {
    public void reverse(int[] arr,int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public void rotate(int[] nums, int k) {
        int d=k%nums.length;
        //System.out.println(d);
       reverse(nums,0,nums.length-1);
       reverse(nums,0,d-1);
       reverse(nums,d,nums.length-1);
    }
}