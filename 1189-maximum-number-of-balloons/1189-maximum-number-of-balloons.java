class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer> map1=new HashMap<>();
        int min=9999;
                HashMap<Character,Integer> map2=new HashMap<>();
                map1.put('b',1);
                 map1.put('a',1);
                map1.put('l',2);
                map1.put('o',2);
                map1.put('n',1);
                for(int i=0;i<text.length();i++){
                    char ch=text.charAt(i);
                    map2.put(ch,map2.getOrDefault(ch,0)+1);
                }
                for(char ch:map1.keySet()){
                    if(!map2.containsKey(ch)){
                        return 0;
                    }
                    else{
                        int s=map2.get(ch)/map1.get(ch);
                        min=Math.min(s,min);

                    }
                }

return min;


        
    }
}