import java.util.Scanner;

/**
 * arrayElementInsertion
 */
public class arrayElementInsertion {

    public static void main(String[] args) {
        final int N = 10;
        int[] array = new int[N];

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập giá trị cần chèn: ");
        int value = scanner.nextInt();

        System.out.print("Nhập vị trí cần chèn: ");
        int index = scanner.nextInt();

        // Vị trí cuối cùng không thể chèn vì mảng không còn ô trống để dịch phải.
        if (index < 0 || index >= array.length - 1) {
            System.out.println("Không thể chèn phần tử vào mảng.");
        } else {
            for (int i = array.length - 1; i > index; i--) {
                array[i] = array[i - 1];
            }
            array[index] = value;

            System.out.println("Mảng sau khi chèn:");
            for (int element : array) {
                System.out.print(element + " ");
            }
        }

        scanner.close();
    }
}
