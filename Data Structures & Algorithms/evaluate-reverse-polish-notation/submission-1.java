class Solution {
    public int evalRPN(String[] tokens) {
      Deque<Integer> s=new ArrayDeque<>();
    for(String  i: tokens){
    if(!i.equals("+")
    
    &&!i.equals("-")

    &&!i.equals("*")&&

    !i.equals("/")){

    s.push(Integer.parseInt(i));}   
        else{
            int num1=s.pop();
            int num2=s.pop();
            if(i.equals("+")){
                s.push(num1+num2);
            }
            else if(i.equals("-")){

                s.push(num2-num1);

                }
           else if(i.equals("*")){

                s.push(num1*num2);

                }
        else{

                s.push(num2/num1);

                }


            }


            }
        int res=s.pop();

    return res;


            }
        }
    
    

