class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for(int i=0; i<words.length; i++){
            String k = words[i];
            ans += k;
            if(s.length() == ans.length()){
                return s.equals(ans);
            }
        }
        return false;
    }
}