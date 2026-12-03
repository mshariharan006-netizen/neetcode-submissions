class Solution {
    public int findDuplicate(int[] nums) {
       HashMap<Integer,Integer> map=new HashMap<>();
      for(int num:nums){
       if(map.containsKey(num)){
        map.put(num,map.get(num)+1);
       } 
       else{
        map.put(num,1);
       }}
       int max=0;
       int key=0;
       for(int i=0;i<nums.length;i++){
        if(map.get(nums[i])>max){
             key=nums[i];
             max=map.get(nums[i]);
        }
       }
       return key;
    }
}
