package pr4.interfaces.services;

public class CountingSort {
    public static void countingSort(int[] arr) {
        int[] count = new int[11]; 

        for (int i : arr) {
            count[i]++;
        }

        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 1, 4, 3, 2, 6, 5, 1};

        countingSort(arr);

        System.out.println("Sorted array based on the frequency of the elements:");
        for (int i : arr) {
            System.out.print(i + ", ");
        }
    }
}