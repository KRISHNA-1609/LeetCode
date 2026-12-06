class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arr[] = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        
        for(int i=0;i<n;i++){
            int required = target-nums[i];
            if(map.containsKey(required)){//true
                arr[0] = map.get(required);//update
                arr[1] = i;
                return arr;
            }
            map.put(nums[i],i);//insert
        }
        return arr;
    }
}