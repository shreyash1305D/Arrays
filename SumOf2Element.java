public class SumOf2Element {
    public static void main(String[] args) {
        int a[] = {18,4,12,19,11,20,3,10,16,15};
        int key=39;
        m1(a,key);
    }
    public static void  m1(int a[], int key){
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(key == a[i]+a[j]){
                    System.out.println(a[i]+"\t"+a[j]);
                }
            }
        }
    }
}
