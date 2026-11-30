
class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        int n=nums1.length;
        int[] ans=new int[n];
        TreeMap<Integer,Integer> map=new TreeMap<>();
        for(int x:nums1){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(int i=0;i<n;i++){
            Integer key=map.higherKey(nums2[i]);
            if(key==null) key=map.firstKey();
            ans[i]=key;
            map.put(key,map.get(key)-1);
            if(map.get(key)==0) map.remove(key);
        }
        return ans;
    }
}
