import java.io.*;
import java.util.StringTokenizer;

public class Task3 {
    static long[] selectionSort(long[] a) {
        long comparisons = 0;
        long swaps = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                comparisons++;
                if (a[j] < a[minIndex]) minIndex = j;
            }
            // Считаем только реальные обмены разных позиций.
            if (minIndex != i) {
                long temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
                swaps++;
            }
        }
        return new long[]{comparisons, swaps};
    }

    public static void main(String[] args) throws IOException {
        FastScanner in = new FastScanner();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        int n = in.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = in.nextLong();
        long[] metrics = selectionSort(a);
        printArray(a, out);
        out.println(metrics[0] + " " + metrics[1]);
        out.flush();
    }

    static void printArray(long[] a, PrintWriter out) {
        for (int i = 0; i < a.length; i++) {
            if (i > 0) out.print(" ");
            out.print(a[i]);
        }
        out.println();
    }

    static class FastScanner {
        private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer tokens = new StringTokenizer("");

        String next() throws IOException {
            while (!tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) throw new EOFException();
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException { return Integer.parseInt(next()); }
        long nextLong() throws IOException { return Long.parseLong(next()); }
    }
}
