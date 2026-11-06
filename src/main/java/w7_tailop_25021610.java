import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */
    public static List<Double> runningMedian(List<Integer> a) {
        PriorityQueue<Integer> lowers = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> uppers = new PriorityQueue<>();

        List<Double> medians = new ArrayList<>();

        for (int number : a) {
            if (lowers.isEmpty() || number <= lowers.peek()) {
                lowers.add(number);
            } else {
                uppers.add(number);
            }

            if (lowers.size() > uppers.size() + 1) {
                uppers.add(lowers.poll());
            } else if (uppers.size() > lowers.size()) {
                lowers.add(uppers.poll());
            }
            if (lowers.size() == uppers.size()) {
                medians.add(lowers.peek() / 2.0 + uppers.peek() / 2.0);
            } else {
                medians.add((double) lowers.peek());
            }
        }

        return medians;
    }
}

public class w7_tailop_25021610 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = IntStream.range(0, aCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Double> result = Result.runningMedian(a);
        bufferedWriter.write(
                result.stream()
                        .map(d -> String.format(Locale.US, "%.1f", d))
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
