import java.util.*;

public class NewPairs {
    public static int pairs(int k, List<Integer> arr) {
        HashSet<Integer> number = new HashSet<>(arr);
        int count = 0;

        for (Integer x : arr)
        {
            if (number.contains(x-k))
            {
                count++;
            }
        }

        return count;
    }
}