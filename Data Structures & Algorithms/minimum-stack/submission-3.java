
class MinStack {

    List<Integer> stack;
    Stack<Integer> minStack;
    int min;

    public MinStack() {
        stack = new ArrayList<>();
        minStack = new Stack<>();
        min = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        stack.add(val);
        min = Math.min(min, val);
        minStack.push(val);
        minStack.push(min);
    }
    
    public void pop() {
        stack.remove(stack.size() - 1);
        minStack.pop();
        minStack.pop();
        min = !minStack.isEmpty() ? minStack.peek() : Integer.MAX_VALUE;
    }
    
    public int top() {
        return stack.get(stack.size() - 1);
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
