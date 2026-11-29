class MyQueue {

    Stack<Integer> ip ;
    Stack<Integer> op ;

    public MyQueue() {

        ip = new Stack<>();
        op = new Stack<>();

    }
    
    public void push(int x) {
        
        ip.push(x);
    }
    
    public int pop() {

        int size = ip.size();
        while(size-->0){
            op.push(ip.pop());
        }

        int peek = op.pop();

        while(!op.isEmpty()){
            ip.push(op.pop());
        }

        return peek;



    }
    
    public int peek() {

        int size = ip.size();
        while(size-->0){
            op.push(ip.pop());
        }

        int peek = op.peek();

        while(!op.isEmpty()){
            ip.push(op.pop());
        }

        return peek;
        
    }
    
    public boolean empty() {

        return ip.isEmpty();
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */