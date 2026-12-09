class Solution {
    public String reverseWords(String s) {
      Stack<String>stack=new Stack<>();
      int i=0;
      while(i<s.length())
      {
        StringBuilder str=new StringBuilder();
         while(i<s.length() && s.charAt(i)==' '){
            i++;
            continue;
        }
        while(i<s.length() && s.charAt(i)!=' '){
            str.append(s.charAt(i));
            i++;
        }
        if(i<s.length() && s.charAt(i)==' '){
            i++;
        }
        if(str.length()!=0){
            stack.push(str.toString());
        }


      } 
      StringBuilder str=new StringBuilder();
      while(stack.size()>1) {
        str.append(stack.pop()+" ");

      }
      str.append(stack.pop());
      return str.toString();
    }
}