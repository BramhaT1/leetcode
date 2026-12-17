package AmazonInterview2;
import java.util.List;
import java.util.ArrayList;
public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {9,6,4,2,3,5,7,0,1};

        boolean zeroPresent = false;

        for (int i = 0; i < arr.length; i++) {

            int value = Math.abs(arr[i]);

            if (value == 0) {
                zeroPresent = true;
            } else if (value < arr.length) {
                if (arr[value] > 0) {
                    arr[value] = -arr[value];
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        if (!zeroPresent) {
            result.add(0);
        }

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > 0) {
                result.add(i);
            }
        }

        System.out.println(result);
    }
}

