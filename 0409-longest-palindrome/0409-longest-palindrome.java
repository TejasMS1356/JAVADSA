class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int count=0;
        int count1=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);

        }
        for(char ch:map.keySet()){
            if(map.get(ch)%2==0){
                count+=map.get(ch);
            }
            else{
                count+=map.get(ch)-1;
                                count1=1;

                
            }
           
            
            
        }

        return count+count1;
    }
}