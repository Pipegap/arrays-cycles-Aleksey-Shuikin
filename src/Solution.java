import javax.xml.transform.Source;
import java.util.Arrays;

public class Solution {
    public static void main(String[] args) {
        // Задание 1
        System.out.println("================================Задание 1=========================");
        int[] nums = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29};
        System.out.println(Arrays.toString(nums));
        for (int i = nums.length - 1; i > 0; i--) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
        // Задание 2
        System.out.println("================================Задание 2=========================");
        int start = 0;
        int[] nums2 = new int[12];
        for (int i = 0; i < nums2.length; i++) {
            start += 2;
            nums2[i] = start;
            System.out.print(nums2[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < nums2.length; i++) {
            System.out.println(nums2[i]);
        }

        // Задание 3
        System.out.println("================================Задание 3=========================");
        int[] nums3 = new int[100];
        int max = -1000;
        int min = 1000;
        int sum = 0;
        for (int num: nums3) {
            num = (int) (Math.random() * 101);
            sum += num;
            if (num > max) {
                max = num;
            } else if (num < min) {
                min = num;
            }
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Максимальное значение: " + max);
        System.out.println("Минимальное значение: " + min);
        System.out.println("Среднее значение: " + ((double) sum / nums3.length));

        // Задание 4
        System.out.println("================================Задание 4=========================");
        int a = 5;
        do {
            if (a % 5 == 0) {
                System.out.print(a + " ");
            }
            a += 1;
        } while (a <= 100);
        System.out.println();

        // Задание 5
        System.out.println("================================Задание 5=========================");
        int[] binArray = {0, 1, 0, 0, 0, 1, 0, 1, 1, 0, 1, 0, 1, 1, 1, 0, 1};
        for (int i = 0; i < binArray.length; i++) {
            if (binArray[i] == 0) {
                binArray[i] = 1;
            } else {
                binArray[i] = 0;
            }
        }
        System.out.println(Arrays.toString(binArray));

        // Задание 6
        System.out.println("================================Задание 6=========================");
        int[][] matrix = new int[3][3];
        for (int i = 0; i < matrix.length; i++) {
            matrix[i][i] = 1;
        }
        System.out.println(Arrays.deepToString(matrix));

    }
}
