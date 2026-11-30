class Solution {
    public boolean hasDuplicate(int[] nums) {
     HashMap <Integer,Integer> check= new HashMap<>();
     int value=0;
     if(nums.length==0){
        return false;
     }
     for(int i=0;i<nums.length;i++){
       if(check.containsKey(nums[i])){
        value=check.get(nums[i])+1;
        check.put(nums[i],value);
       }
       else{
        check.put(nums[i],1);
       }
     }
    for(int i=0;i<nums.length;i++){
        if(check.get(nums[i])>1){
            return true;
        }}

     return false; 
    }
}