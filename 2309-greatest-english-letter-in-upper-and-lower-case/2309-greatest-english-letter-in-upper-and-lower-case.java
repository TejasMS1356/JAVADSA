class Solution {
    public String greatestLetter(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int k=0;

        char[] arr=new char[s.length()];

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isLowerCase(ch) && map.containsKey((char)(ch-32))){
                arr[k]=(char)(ch-32);
                k++;
            }
            else if(Character.isUpperCase(ch) && map.containsKey((char)(ch+32))){
                arr[k]=ch;
                k++;
            }
        }

        if(k==0){
            return "";
        }

        char max=arr[0];

        for(int i=1;i<k;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }

        return String.valueOf(max);
    }
}