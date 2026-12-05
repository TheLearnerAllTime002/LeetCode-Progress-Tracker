class Solution {
    public void reverseString(char[] s) {
        // int left = 0;
        // int right = s.length -1;

        // while(left<right){
        //     s[left] = (char)(s[left] ^ s[right]);
        //     s[right] = (char)(s[left] ^ s[right]);
        //     s[left] = (char)(s[left] ^ s[right]);

        //     left++;
        //     right--;
        // }

        // using JAVA Stringbuilder 
        StringBuilder reverse = new StringBuilder(new String(s)).reverse();
        for(int i=0; i<s.length; i++){
            s[i] = reverse.charAt (i);
        }

    }
}