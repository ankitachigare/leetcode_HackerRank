// import java.util.ArrayDeque;
// import java.util.Deque;
// class Solution {
//     public int addDigits(int num) {
        // int sum=0;
        // int num1=num;
        // Deque<Integer> stack = new ArrayDeque<>();
        // if(num<=9){
        //     return num;
        // }
        // while(num1>9){
        //     num=num1;
        //     while(num>=0){
        //         stack.push(num%10);
        //         num/=10;
        //     }
        //     sum=stack.pop()+stack.pop();
        //     num1=sum;
        // }
        // return sum;
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int addDigits(int num) {
        if (num <= 9) {
            return num;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        while (num > 9) {
            // 1. Push all digits (stop when num reaches 0)
            while (num > 0) {
                stack.push(num % 10);
                num /= 10;
            }  
            // 2. Pop and sum ALL digits in the stack
            int sum = 0;
            while (!stack.isEmpty()) {
                sum += stack.pop();
            }          
            num = sum; // Update num for the next round
        }        
        return num;
    }
}
