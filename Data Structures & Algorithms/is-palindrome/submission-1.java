class Solution {
    public boolean isPalindrome(String str) {
        int s = 0;
        int e = str.length()-1;

        while(s<e){
            char left = str.charAt(s);
            char right = str.charAt(e);

            if(!((left>='A' && left<='Z') || (left>='a' && left<='z') || (left>='0' && left<='9'))){
                s++;
                continue;
            }

            if(!((right>='A' && right<='Z') || (right>='a' && right<='z') || (right>='0' && right<='9'))){
                e--;
                continue;
            }

            if(left>='A' && left<='Z') left = (char)(left+32);
            if(right>='A' && right<='Z') right = (char)(right+32);

            if(left!=right) return false;

            s++;
            e--;
        }

        return true;
    }
}