import java.util.*;
class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int n =s1.length();
        int[] s1arr = new int[26];
        int[] s2arr = new int[26];
        int count=0;
        for(int i=0;i<n;i++){
            char s = s1.charAt(i);
            char ss = s2.charAt(i);

            if(s!=ss){
                count++;
            }
            if(count>2){
                return false;
            }

            s1arr[s-'a']++;
            s2arr[ss-'a']++;


        }    
        return Arrays.equals(s1arr,s2arr);
    }
}