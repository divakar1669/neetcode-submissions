class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        Stack<Character> stack = new Stack<>();

        for(int i=0;i<n;i++){

            char c = s.charAt(i);
            if( c == '{' || c == '[' || c == '('){
                stack.push(c);
            }
            else if(c == ')'){
                if(stack.isEmpty() || stack.peek() != '('){
                    return false;
                }
                stack.pop();
            }
            else if(c == ']'){
                if(stack.isEmpty() || stack.peek() != '['){
                    return false;
                }
                stack.pop();
            }
            else if(c == '}'){
                if(stack.isEmpty() || stack.peek() != '{'){
                    return false;
                }
                stack.pop();
            }
            else{
                return false;
            }

        }

        return (stack.isEmpty()) ? true : false;
        
    }
}
