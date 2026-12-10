class Solution {
    public int arrangeCoins(int n) {
        int a=1;
        while(n>=a){
            n-=a;
            a++;
        }
        return a-1;
    }
}