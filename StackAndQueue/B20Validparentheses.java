package StackAndQueue;

import java.util.Scanner;
import java.util.Stack;

public class B20Validparentheses {

    static public Boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '[' || c == '(' || c == '{' || c == '<') {
                st.push(c);
            } else if (c == ')' || c == '}' || c == ']' || c == '>') {
                if (st.empty())
                    return false;
                char top = st.pop();
                if (c == ')' && top != '(')
                    return false;
                if (c == '}' && top != '{')
                    return false;
                if (c == ']' && top != '[')
                    return false;
                if (c == '>' && top != '<')
                    return false;
            }
        }
        return st.empty();

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if (isValid(s))
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
