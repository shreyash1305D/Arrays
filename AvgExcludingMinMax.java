public class AvgExcludingMinMax {
    public static void main(String args[]) {
        int[] arr = {5, 7, 2, 4, 9};
        System.out.println(AvgExcludingMinMax.avgExcludingMinMax(arr));
    }
    public static float avgExcludingMinMax(int arr[]){

        int max= arr[0], min = arr[0];
        float sum=arr[0];
        for(int i=1;i<arr.length;i++){
            sum +=arr[i];
            if(arr[i] > max){
                max = arr[i];
            }
            else if (arr[i]< min) {
                min = arr[i];
            }
        }
        float avg=((sum-min-max)/(arr.length-2));

        return avg;
    }
    
}
