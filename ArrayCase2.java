public class ArrayCase2 {
    public static void main(String[] args) {
        int [] arr= {5,8,12,6};
        int sum =0;
        for(int num : arr){
            sum += num;
        }
        System.out.println("Sum = "+sum);
    }
}
