class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
    int[] r=new int[temperatures.length];
   for(int i=0;i<temperatures.length;i++){
    int max=-1;
    for(int j=i+1;j<temperatures .length;j++){
        if(temperatures[j]>temperatures [i]){
            max=(j-i);
            r[i]=max;
            break;
        }
    }
    if(max==-1){
      r[i]=0;
    }
   }
   return r;
    }
}
