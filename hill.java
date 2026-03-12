import java.util.*;

public class hill{

    static int hillClimb(int[] arr) {
        int current = 0;

        while (true) {
            int next = current;

            if (current > 0 && arr[current - 1] > arr[next]) {
                next = current - 1;
            }

            if (current < arr.length - 1 && arr[current + 1] > arr[next]) {
                next = current + 1;
            }

            if (next == current) {
                return arr[current];
            }

            current = next;
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 7, 6, 9, 4};

        int result = hillClimb(arr);

        System.out.println(result);
    }
}