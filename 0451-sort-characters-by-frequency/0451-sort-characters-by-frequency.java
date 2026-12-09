class Solution {
    class Pair{
        Character ch;
        int count;

        Pair(Character ch,int count){
            this.ch=ch;
            this.count=count;
        }
    }
    public String frequencySort(String s) {

        //storing the element
        HashMap<Character, Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){

            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);

        }

        //keeping the element in priorityQueue
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->b.count-a.count);
        for(Character ch:map.keySet()){

            pq.add(new Pair(ch,map.get(ch)));
        }

        StringBuilder str=new StringBuilder();
        //reteriveing the element
        while(!pq.isEmpty())
        {

            Pair p=pq.remove();
            int num=p.count;
            for(int i=0;i<num;i++){
                str.append(p.ch);
            }


        }
        return str.toString();


    }
}