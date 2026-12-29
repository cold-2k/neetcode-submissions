class Solution {
    public boolean isValid(String s) {
        // 1. use a stack to store all opening brackets
        char[] stack = new char[s.length()];
        int top = -1;
        
        // 2. for each closing bracket, check the top of stack
        for (char c: s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack[++top] = c;
            } else {
                if ( top != -1 &&
                    ((c == ')' && stack[top] == '(') ||
                    (c == '}' && stack[top] == '{') ||
                    (c == ']' && stack[top] == '[')))
                    top--;
                else {
                    return false;
                }
            }
        }

        return top == -1;
    }
}
