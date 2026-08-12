public class FindAvgOfOddInArray {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50,61};
        double avg=0 ,count=0;
        for(int i=0;i<=a.length-1;i++){
            if(a[i]%2!=0){
                avg+=a[i];
                count++;
                
            }
            avg /=count;
        }
            System.out.print(count+"\t");
        
        System.out.print(avg);
    }
}
