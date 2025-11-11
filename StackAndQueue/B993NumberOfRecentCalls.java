package StackAndQueue;

import java.util.LinkedList;
import java.util.Queue;

public class B993NumberOfRecentCalls {

    static Queue<Integer> q;

    public B993NumberOfRecentCalls() {
        q = new LinkedList<>();
    }
    
    public int ping(int t) {
        q.add(t);
        while(!q.isEmpty() && q.peek() < t-3000){
            q.poll();
        }
        return q.size();

    }
    public static void main(String[] args) {
        
    }
}