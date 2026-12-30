class MinStack {

    long min;
    Stack<Long> s;

    public MinStack() {
        min = Long.MAX_VALUE;
        s = new Stack<>();
    }

    public void push(int val) {
        if (s.isEmpty()) {
            min = val;
            s.push((long) val);
        }
        else if (val < min) {
            long encoded = 2L * val - min;
            s.push(encoded);
            min = val;
        }
        else {
            s.push((long) val);
        }
    }

    public void pop() {
        long val = s.pop();

        if (val < min) {
            min = 2 * min - val;
        }

        if (s.isEmpty()) {
            min = Long.MAX_VALUE;
        }
    }

    public int top() {
        long val = s.peek();

        if (val < min)
            return (int) min;

        return (int) val;
    }

    public int getMin() {
        return (int) min;
    }
}