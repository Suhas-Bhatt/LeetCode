class Solution {
    public boolean validDigit(int n, int x) {
        return (""+n).indexOf(""+x)>0;
    }
}