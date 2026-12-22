class Solution {
    public int minDeletion(String s, int k) {
        int[] fre = new int[26];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            fre[ch - 'a']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=0; i<26; i++){
            if(fre[i] > 0)pq.offer(fre[i]);
        }
        int count = 0;
        while(pq.size() > k)count += pq.poll();
        return count;
    }
}