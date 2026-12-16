class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int ans=nums.length/2;
        for(int num:nums){
             map.put(num, map.getOrDefault(num, 0) + 1);
            int count=map.get(num);
            if(count>ans){
                return num;
            }
            

        }
        return -1;
    }
}