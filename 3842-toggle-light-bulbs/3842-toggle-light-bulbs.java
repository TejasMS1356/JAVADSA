class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer> ls=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int bub=bulbs.get(i);
            map.put(bub,map.getOrDefault(bub,0)+1);
        }
        for(int i:map.keySet()){
            if(map.getOrDefault(i,0)%2!=0){
                ls.add(i);
            }
        }
            Collections.sort(ls);
return ls;
        
    }
}