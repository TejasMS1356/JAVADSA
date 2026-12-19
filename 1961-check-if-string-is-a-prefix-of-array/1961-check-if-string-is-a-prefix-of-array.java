class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0;
        for(int i=0;i<words.length;i++){
            
            int count=words[i].length();
            if (j + count > s.length()) {
    return false;
}
            if(!s.substring(j,j+count).equals(words[i])){
                return false;

            }
            j=j+count;
            if (j == s.length()) {
    return true;
}
        }
        return j == s.length();
        
    }
}