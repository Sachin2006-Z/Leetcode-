
class TimeMap {
    HashMap<String,List<int[]>> map=new HashMap<>();
    HashMap<String,List<String>> values=new HashMap<>();
    public TimeMap() {
    }
    public void set(String key,String value,int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        values.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new int[]{timestamp});
        values.get(key).add(value);
    }
    public String get(String key,int timestamp) {
        if(!map.containsKey(key)) return "";
        List<int[]> times=map.get(key);
        List<String> vals=values.get(key);
        int low=0,high=times.size()-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(times.get(mid)[0]<=timestamp){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans==-1?"":vals.get(ans);
    }
}
