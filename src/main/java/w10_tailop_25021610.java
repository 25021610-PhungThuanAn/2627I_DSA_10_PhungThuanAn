import java.util.Scanner;
public class w10_tailop_25021610 {

    static class Pair
    {
        int min;
        int max;

        Pair(int min,int max)
        {
            this.min = min;
            this.max = max;
        }
    }

    public static Pair findMinMax(int[] arr, int low, int high) {
        if (low == high) {
            return new Pair(arr[low], arr[low]);
        }

        if (high == low + 1) {
            if (arr[low] < arr[high]) {
                return new Pair(arr[low], arr[high]);
            } else {
                return new Pair(arr[high], arr[low]);
            }
        }

        int mid = low + (high - low) / 2;

        Pair leftResult = findMinMax(arr, low, mid);
        Pair rightResult = findMinMax(arr, mid + 1, high);

        int overallMin = Math.min(leftResult.min, rightResult.min);
        int overallMax = Math.max(leftResult.max, rightResult.max);

        return new Pair(overallMin, overallMax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Dãy số rỗng.");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Pair result = findMinMax(arr, 0, n - 1);

        System.out.println("Min: " + result.min);
        System.out.println("Max: " + result.max);

        sc.close();
    }
}



