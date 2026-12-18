import java.util.Stack;

public class removeKDigits {
    class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>() ;
        for(int i = 0; i < num.length(); i++ ) {
            char curr = num.charAt(i); 
             while(!stack.isEmpty() && k > 0 && stack.peek() > curr) {
                stack.pop(); 
                k--; 
             }
             stack.push(curr); 
        }
        while(k > 0) {
            stack.pop();
            k--; 
        }
        String result = ""; 
        for(char i : stack) {
            if(result.length() > 0 || i!= '0') { // no 0's at front 
                result += i;
            }
        }
        if(result.length() == 0) {
            return "0";
        }
        return result; 
    }
    // time complexity = O(n), Space complexity = O(n); 
}
}
