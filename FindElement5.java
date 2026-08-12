public class FindElement5 {
    public static void main(String[] args) {
        int a[] = {13,15,130,178,22,27,55,33,51};
        m1(a, 3);
        
    }
    public static void m1(int a[],int n){
        for(int i=0;i<a.length;i++){
            int temp=a[i];
            while (temp !=0) {
                if(temp % 10 ==n){
                    System.out.println(a[i]);
                    break;
                }
                temp /=10;
            }
        }
    }
}
