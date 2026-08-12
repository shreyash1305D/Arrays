public class ArrayCase4 {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55};
        int sum=0,count=0;
         System.out.print("Odd elements = " );
        for(int num :arr){
            if(num % 2 !=0){
                sum += num;
                System.out.print(num+", ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Sum = "+sum);
        int avg  = sum/count;
        
        System.out.println(avg);
    }
}
