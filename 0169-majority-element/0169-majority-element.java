class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int ans=nums.length/2;
        for(int num:nums){
            
            int count=map.getOrDefault(num,0)+1;
            if(count>ans){
                return num;
            }
            map.put(num,count);

        }
        return -1;
    }
}