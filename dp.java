import java.util.Arrays;

//Level 1: Count the Ways (Same pattern as Climbing Stairs)
//Problem 1: Hopping Rabbit
//A rabbit is standing at position 0 and wants to reach position n.
//In one move, it can jump:
//        1 step
//2 steps
//Return the number of different ways to reach n.
//        Example:
//n = 4
//
//Ways:
//
//        1+1+1+1
//        1+1+2
//        1+2+1
//        2+1+1
//        2+2
//Answer = 5
//
class solutions{
    public int  func(int n) {
        int prev3=1;
        int prev2=1;
        int prev=2;
        for (int i = 3; i <=n ; i++) {
        int curr=prev2+prev3+prev;
        prev3=prev2;
        prev2=prev;
        prev=curr;
        }
        return prev;
}
}
