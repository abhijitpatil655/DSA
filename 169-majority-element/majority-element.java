class Solution {
    public int majorityElement(int[] nums) {
        //create Hashmap
        HashMap<Integer,Integer> map = new HashMap<>();

        // run a loop on array nums and add elements and there frequencies in map
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }

        // check which element is occured most in array by running a loop on map
        Set<Integer> keySet = map.keySet();
        for(Integer key : keySet){
            if(map.get(key) > nums.length/2){
                return key;
            }
        }
        return -1;
    }
}