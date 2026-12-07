class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0, j=0, len=0, n=s.length();
        Map<Character,Integer> freq = new HashMap<>();

        while(j<n){
            char ch = s.charAt(j);
            int f = freq.getOrDefault(ch,0);
            if(f==0) freq.put(ch,0);
            
            while(freq.get(ch)!=0){
                freq.put(s.charAt(i),freq.get(s.charAt(i))-1);
                i++;
            }

            len = Math.max(len,j-i+1);
            freq.put(ch,1);
            j++;
        }

        return len;
    }
}
