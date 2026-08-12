public class OddEvenAvg {
    public static void main(String[] args) {
        int a[] = {10,20,30,11,21,31};
        double oddAvg=0,evenAvg=0,count=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2 !=0){
                oddAvg +=a[i];
                count++;
            }
            else{
                evenAvg +=a[i];
            }
        }
        oddAvg /= count;
        evenAvg /= a.length-count;
        System.out.println(oddAvg);
        System.out.println(evenAvg);
    }
}
