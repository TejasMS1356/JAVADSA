class Solution {
    public int firstMatchingIndex(String s) {
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        char chh=s.charAt(s.length()-i-1);
        if(ch==chh){
            return i;
        }
    }
        return -1;
    }
}