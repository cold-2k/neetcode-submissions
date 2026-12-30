class Solution {
    public int calPoints(String[] operations) {
        var stack = new int[operations.length];
        int top = -1;

        for (String s: operations) {
            switch(s) {
                case "D":
                    stack[++top] = stack[top-1] * 2;
                    break;
                case "+":
                    stack[++top] = stack[top-1] + stack[top-2];
                    break;
                case "C":
                    top--;
                    break;

                default:
                    stack[++top] = Integer.parseInt(s);            
            }
        }

        return Arrays.stream(stack, 0, top+1).sum();
    }
}