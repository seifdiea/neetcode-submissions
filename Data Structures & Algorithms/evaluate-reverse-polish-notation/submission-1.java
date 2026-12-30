class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> s = new Stack<>();

        for(String t : tokens){
            char c = t.charAt(0);
            if(t.length()==1){
                switch(c){
                    case '+':
                        s.push(s.pop() + s.pop());
                        break;
                    case '-':
                        int val2 = s.pop();
                        int val1 = s.pop();
                        s.push(val1-val2);
                        break;
                    case '*':
                        s.push(s.pop() * s.pop());
                        break;
                    case '/':
                        int val4 = s.pop();
                        int val3 = s.pop();
                        s.push(val3/val4);
                        break;
                    default:
                        s.push(Integer.parseInt(t));
                }
            }
            else{
                s.push(Integer.parseInt(t));
            }
        }

        return s.pop();
        
    }
}
