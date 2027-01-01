

class Solution {
    public boolean isValid(String s) {
        
        Deque<Character> st=new ArrayDeque<>();
        char var='a';
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('||s.charAt(i)=='{'|| s.charAt(i)=='['){
                st.push(s.charAt(i));}
else{
    if(s.charAt(i)==')'){
        var='(';
    }
    if(s.charAt(i)=='}'){

        var='{';

        }
    if(s.charAt(i)==']'){

        var='[';

        }
    try{
    if(!st.isEmpty() && var!=st.peek()){
      
        return false;
     
    }
    
    }
    catch(Exception e){
        return false;
    }
    
if(!st.isEmpty()){
   st.pop();} 
else{
    return false;
} } 
    }



if(st.isEmpty()){
    return true;
}
return false;
            }}
    
        
    

