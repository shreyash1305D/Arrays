public class SecoundMax {
    public static void main(String[] args) {
        int a[] = {10,20,30,40,50};
        int max = a[0],smax=0;
        for(int i=0;i<a.length;i++){
            if(a[i] > max){
                smax=max;
                max=a[i];
            }
            else if(a[i] > smax && a[i] != max){
                smax = a[i];
            }
        }
        System.out.println(smax);
        System.out.println(max);
    }
}
