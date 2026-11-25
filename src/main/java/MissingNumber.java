import java.util.*;

public class MissingNumber {
    public static List<Integer> missingNumbersHash(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> freqMap = new HashMap<>();

        // 1. Đếm tần suất các phần tử trong B
        for (int x : brr) {
            freqMap.put(x, freqMap.getOrDefault(x, 0) + 1);
        }

        // 2. Trừ đi tần suất các phần tử có trong A
        for (int x : arr) {
            freqMap.put(x, freqMap.get(x) - 1);
        }

        // 3. Lọc ra các số có tần suất dư > 0
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > 0) {
                result.add(entry.getKey());
            }
        }

        // 4. Sắp xếp kết quả tăng dần
        Collections.sort(result);
        return result;
    }

    public static List<Integer> missingNumbersSort(List<Integer> arr, List<Integer> brr) {
        Collections.sort(arr);
        Collections.sort(brr);

        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < arr.size() && j < brr.size()) {
            // Ép về kiểu nguyên thủy int để tránh lỗi so sánh tham chiếu Integer
            int a = arr.get(i);
            int b = brr.get(j);

            if (a == b) {
                i++;
                j++;
            } else {
                if (result.isEmpty() || result.get(result.size() - 1) != b) {
                    result.add(b);
                }
                j++;
            }
        }

        while (j < brr.size()) {
            int b = brr.get(j);
            if (result.isEmpty() || result.get(result.size() - 1) != b) {
                result.add(b);
            }
            j++;
        }

        return result;
    }

    public static List<Integer> missingNumbersCOunting(List<Integer> arr, List<Integer> brr) {
        int minVal = Collections.min(brr);
        int[] freq = new int[101]; // Khoảng giá trị tối đa là 100 + 1 phần tử

        // 1. Đếm tần suất của B
        for (int x : brr) {
            freq[x - minVal]++;
        }

        // 2. Trừ tần suất của A
        for (int x : arr) {
            freq[x - minVal]--;
        }

        // 3. Duyệt theo chỉ số tăng dần -> kết quả tự động tăng dần
        List<Integer> result = new ArrayList<>();
        for (int idx = 0; idx < freq.length; idx++) {
            if (freq[idx] > 0) {
                result.add(minVal + idx);
            }
        }

        return result;
    }
}

