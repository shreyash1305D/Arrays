public class FindDuplictaes {
    public static void main(String[] args) {
        int a[] = {5,2,9,1,2,5};
        findDuplictaes(a);
        
    }
    public static void findDuplictaes(int a[]){
        boolean visited[] = new boolean[a.length];
        for(int i=0;i<a.length;i++){
            if(visited[i]) continue;

            boolean isDuplicate = false;
            for(int j=i+1;j<a.length;j++){
                if(a[i] == a[j]){
                    visited[j] = true;
                    isDuplicate = true;
                }
            }
            if(isDuplicate){
                System.out.print(a[i] + " ");
            }
        }
    }
    
}
