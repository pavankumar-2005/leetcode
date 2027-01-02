class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                if(!ans.contains(ch - '0'))ans.add(ch - '0');
            }
        }
        Collections.sort(ans);
        if(ans.size() < 2)return -1;
        return ans.get(ans.size()-2);
    }
}