class Solution {
    public int characterReplacement(String s, int k) {
        int i=0, j=0, len=0, max=0, n=s.length();
        int[] freq = new int[26];

        while(j<n){
            char c = s.charAt(j);
            freq[(int)(c-'A')]++;

            max = Math.max(freq[(int)(c-'A')],max);

            while((j-i+1)-max>k){
                freq[(int)(s.charAt(i)-'A')]--;
                i++;
            }

            len = Math.max(len,j-i+1);
            j++;
        }

        return len;
    }
}
