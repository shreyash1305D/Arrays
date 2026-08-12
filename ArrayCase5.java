public class ArrayCase5 {
    public static void main(String[] args) {
        int[] arr = { 5, 10, 15, 20, 25 };

        int evenSum = 0, oddSum = 0;
        int evenCount = 0, oddCount = 0;

        StringBuilder oddElements = new StringBuilder();
        StringBuilder evenElements = new StringBuilder();

        for (int n : arr) {
            if (n % 2 == 0) {
                if (evenCount > 0) {
                    evenElements.append(", ");
                }
                evenElements.append(n);
                evenSum += n;
                evenCount++;
            } else {
                if (oddCount > 0) {
                    oddElements.append(", ");
                }
                oddElements.append(n);
                oddSum += n;
                oddCount++;
            }
        }

        double oddAvg = (oddCount > 0) ? (double) oddSum / oddCount : 0.0;
        double evenAvg = (evenCount > 0) ? (double) evenSum / evenCount : 0.0;

        System.out.println("Odd elements = " + oddElements + "  Average = " + oddAvg);
        System.out.println("Even elements = " + evenElements + "  Average = " + evenAvg);
    }
}