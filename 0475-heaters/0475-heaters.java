
class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int ans=0;
        for(int house:houses){
            int low=0,high=heaters.length-1;
            while(low<high){
                int mid=low+(high-low)/2;
                if(heaters[mid]<house){
                    low=mid+1;
                }else{
                    high=mid;
                }
            }
            int right=heaters[low];
            int left=low>0?heaters[low-1]:Integer.MIN_VALUE;
            int d1=Math.abs(house-right);
            int d2=left==Integer.MIN_VALUE?Integer.MAX_VALUE:Math.abs(house-left);
            ans=Math.max(ans,Math.min(d1,d2));
        }
        return ans;
    }
}
