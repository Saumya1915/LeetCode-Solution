class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character>map=new HashMap<>();
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(!map.containsKey(s.charAt(i)) && !set.contains(t.charAt(i)))
            {
                map.put(s.charAt(i),t.charAt(i));
                set.add(t.charAt(i));
            }
           else if(map.containsKey(s.charAt(i))){
                Character ch=map.get(s.charAt(i));
                if(ch!=t.charAt(i)){
                    return false;
                }
           }
           else if(set.contains(t.charAt(i))){
            return false;
           }
        }
        
        return true;
    }
}