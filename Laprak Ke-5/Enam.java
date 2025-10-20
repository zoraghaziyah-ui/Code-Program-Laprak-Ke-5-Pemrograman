import java.util.Scanner;

public class Enam {
     public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int perulangan = arr[start];
            arr[start] = arr[end];
            arr[end] = perulangan;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] data = {1, 2, 3, 4, 5, 6};
        System.out.print("Masukkan nilai k (jumlah rotasi ke kanan): ");
        int k = input.nextInt();
        int a = data.length;
        reverse(data, 0, a - 1);
        reverse(data, 0, k - 1);
        reverse(data, k, a - 1);
        System.out.println("Array setelah rotasi ke kanan " + a + " langkah:");
        for (int i = 0; i < a; i++) {
            System.out.print(data[i] + " ");
        }
        input.close();
    }
}
