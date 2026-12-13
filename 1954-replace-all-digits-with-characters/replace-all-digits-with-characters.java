class Solution {
    public String replaceDigits(String s) {
        String k = "";
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                k += ch;
            }
            else{
                int d = ch - '0';
                k += (char)(s.charAt(i - 1) + d);
            }
        }
        return k;
    }
}