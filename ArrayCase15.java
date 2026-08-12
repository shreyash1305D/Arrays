public class ArrayCase15 {
     public static void main(String[] args) {
        int num[] = {12, 45, 67, 23, 89, 74,90};
        int max = num[0];
        int secoundMax=0;
        for(int i=1;i<num.length;i++){
            if(num[i] > max){
                secoundMax = max;
                max=num[i];
            }else if( num[i] > secoundMax && num[i] != max){
                secoundMax = num[i];
            }
        }
        System.out.println(secoundMax);
        System.out.println(max);
    }
}
