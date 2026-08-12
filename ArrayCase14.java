public class ArrayCase14 {
    public static void main(String[] args) {
        int num[] = {12, 45, 67, 23, 89, 34};
        int temp = num[0];
        for(int i=1;i<num.length;i++){
            if(num[i] > temp){
                temp=num[i];
            }
        }
        System.out.println(temp);
    }
}
