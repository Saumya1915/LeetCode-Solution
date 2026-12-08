class Solution {
    public boolean checkForEqual(int[] count1, int[] count2){

        for(int i=0;i<26;i++){
            if(count1[i]!=count2[i]){
                return false;
            }
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) 
    {
        if(s1.length()>s2.length()){
            return false;
        }
       int count1[]=new int[26];
       for(int i=0;i<s1.length();i++){

            count1[s1.charAt(i)-'a']++;
       } 
       int count2[]=new int[26];
       int windowSize=s1.length();
       int i=0;
       while(i<windowSize){
         count2[s2.charAt(i)-'a']++;
         i++;
       }

       if(checkForEqual(count1,count2)){
        return true;
       }

       while(i<s2.length()){
        count2[s2.charAt(i-windowSize)-'a']--;
        count2[s2.charAt(i)-'a']++;
        if(checkForEqual(count1,count2)){
            return true;
        }
        i++;
       }
       return false;

    }
}