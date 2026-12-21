
import java.util.Scanner;

public class Rightlead {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] leaders = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[n - 1];
        int count = 0;

        leaders[count++] = max;

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] > max) {
                max = arr[i];
                leaders[count++] = max;
            }
        }

        System.out.println("Leader elements:");

        for (int i = count - 1; i >= 0; i--) {
            System.out.print(leaders[i] + " ");
        }

        sc.close();
    }
}
