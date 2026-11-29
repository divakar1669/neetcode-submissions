class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();
        int n = operations.length;

        for(int i=0;i<n;i++){
            char c = operations[i].charAt(0);
            if(c == '+'){
                int x = stack.pop() , y= stack.pop() ;
                int sum = x+y;
                
                stack.push(y);
                stack.push(x);
                stack.push(sum);
                
            }
            else if(c == 'D'){

                int x =stack.pop() ,
                    doub = 2*x;
                stack.push(x);
                stack.push(doub);

            }
            else if(c == 'C'){
                stack.pop();
            }
            else{
                stack.push(Integer.parseInt(operations[i]));
            }
        }

        int sum = 0;
        while(!stack.isEmpty()){
            sum+=stack.pop();
        }

        return sum;
        
    }
}