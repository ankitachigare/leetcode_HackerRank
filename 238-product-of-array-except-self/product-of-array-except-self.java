import java.util.Arrays;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];   
        Arrays.fill(answer,1);                
        int leftProduct=1;                   
        for (int i=0;i<nums.length;i++) {
            answer[i] *= leftProduct;          
            leftProduct *= nums[i];            
        }
        int rightProduct=1;                  
        for (int i=nums.length-1;i>=0;i--) { 
            answer[i] *= rightProduct;         
            rightProduct *= nums[i];          
        }

        return answer;                        
    }
}

        // int [] answer = new int[nums.length];
        // Arrays.fill(answer,1);
        // for(int i=0;i<nums.length;i++){
        //     int j=0;
        //     while(j<nums.length){
        //         if(j!=i){
        //             answer[i]=answer[i]*nums[j];
        //         }
        //         j++;
        //     }
        // }
        // return answer;
  