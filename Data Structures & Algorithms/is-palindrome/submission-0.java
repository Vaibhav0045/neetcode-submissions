class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            String ch = String.valueOf(s.charAt(i));
            if(ch.matches("[a-zA-Z]")) sb.append(ch.toLowerCase());
            if(ch.matches("[0-9]")) sb.append(ch);
        }

        s = sb.toString();

        int st = 0;
        int ed = s.length()-1;

        while(st<ed){
            if(s.charAt(st)!=s.charAt(ed)) return false;
            st++;
            ed--;
        }
        return true;
    }
}
