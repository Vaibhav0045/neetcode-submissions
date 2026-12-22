class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0;
        int n = s.length(), j=0, i=0;

        Map<Character,Integer> map = new HashMap<>();

        while(j<n){
            char c = s.charAt(j);
            map.put(c,map.getOrDefault(c,0)+1);

            while(map.get(c)>1){
                map.put(s.charAt(i),map.get(s.charAt(i))-1);
                i++;
            }

            len = Math.max(len,j-i+1);
            j++;
        }

        return len;
    }
}
