public class AverageOfArray {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50};
        double avg=0;
        for(int i=0;i<=a.length-1;i++){
            avg+=a[i];
        }
        avg /=a.length;
        System.out.print(avg);
    }
}
