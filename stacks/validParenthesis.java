import java.util.*;
public class validParenthesis {
    // Leetcode Problem #20
    public static void main(String[] args) {
    System.out.println(isValid("(()){}")); // should print true    }
    }
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>(); 
        
        for(char c : s.toCharArray()) {
           if(c == '(') {
            stack.push(')'); 
           } else if (c=='{') {
            stack.push('}');
           } else if(c=='[') {
            stack.push(']'); 
           } else {
            if(stack.isEmpty() || stack.pop() != c) {
                return false; 
            }
           }
        }
        return stack.isEmpty();
    }
// time complexity = O(n), Space complexity = O(n); 

}

