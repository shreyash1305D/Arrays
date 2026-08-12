public class Frequency {
    public static void main(String[] args) {
        int a[] = {5,2,9,1,2,5};
        frequency(a);

    }
    public static void frequency(int a[]){
        boolean visited[] = new boolean[a.length];
        for(int i=0;i<a.length;i++){
            if(visited[i]) continue;

            int count = 1;
            for(int j=i+1;j<a.length;j++){
                
                if(a[i]==a[j]){
                    visited[j] = true;
                    count++;
                }   
            }
            System.out.println(a[i] +" -> "+count +" times");
        }
    }
}
