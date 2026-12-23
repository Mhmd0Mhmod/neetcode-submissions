
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[' || s.charAt(i) == '{' || s.charAt(i) == '(')
                stack.push(s.charAt(i));
            if (s.charAt(i) == ']' || s.charAt(i) == '}' || s.charAt(i) == ')') {

                if (stack.empty())
                    return false;
                if (stack.peek() == '{' && s.charAt(i) == '}')
                    stack.pop();
                else if (stack.peek() == '[' && s.charAt(i) == ']')
                    stack.pop();
                else if (stack.peek() == '(' && s.charAt(i) == ')')
                    stack.pop();
                else
                    return false;
            }
        }
        return stack.empty() ? true : false;

    }
}
