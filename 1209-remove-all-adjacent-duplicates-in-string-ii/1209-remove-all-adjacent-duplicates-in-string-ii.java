class pair {
    char ch;
    int count;

    pair(char ch, int count) {
        this.ch = ch;
        this.count = count;
    }
}



class Solution {
    public String removeDuplicates(String s, int k) {
                Stack<pair> st = new Stack<>();
                int n=s.length();
                for(int i=0;i<s.length();i++){
                    char chh=s.charAt(i);
                    if(st.isEmpty()){
                        st.push(new pair(chh,1));
                        continue;
                    }
                    if(st.peek().ch!=chh){
                        st.push(new pair(chh,1));
                        continue;
                    }
                    if(st.peek().count<k-1){
                        st.peek().count++;
                        continue;
                    }
                    st.pop();
                    
                }
                 StringBuilder ans = new StringBuilder();

        for (pair p : st) {
            for (int j = 0; j < p.count; j++) {
                ans.append(p.ch);
            }
        }

        return ans.toString();

        
    }
}