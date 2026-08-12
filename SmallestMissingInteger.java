import java.util.Arrays;

public class SmallestMissingInteger {
    public static void main(String[] args) {
         //int[] nums = { 1, 2, 3, 2, 5 };
        int[] nums = { 1, 2,3,4,6,7,8,5,10,11,12};
        System.out.println(missingInteger(nums));
    }

    public static int missingInteger(int[] nums) {
        int sum = nums[0];
        for (int i = 0; i < nums.length-1;i++) {
            if(nums[i+1] - nums[i] == 1){ 
                sum+=nums[i+1];
                
            }
            else{
                break;
            }
        }

        Arrays.sort(nums);
        for(int i = 0 ;i< nums.length;i++){
            if(nums[i] == sum){
                sum++;
            }
        }
        return sum;
    }
}
