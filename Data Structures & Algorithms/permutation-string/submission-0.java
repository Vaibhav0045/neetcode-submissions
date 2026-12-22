class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if(n2<n1) return false;

        int[] freq = new int[26];

        for(char c: s1.toCharArray()) freq[(int)(c-'a')]++;

        for(int i=n1-1; i<n2; i++){
            int s = i-n1+1;
            int e = i;

            if(check(s2, s, e, freq)) return true;
        }

        return false;
    }

    boolean check(String str, int s, int e, int[] arr){
        int[] freq = new int[26];

        for(int i=s; i<=e; i++){
            freq[(int)(str.charAt(i)-'a')]++;
        }

        for(int i=0; i<26; i++){
            if(freq[i]!=arr[i]) return false;
        }

        return true;
    }
}
