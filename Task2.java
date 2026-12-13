import java.io.*;
import java.util.StringTokenizer;

public class Task2 {
    public static void main(String[] args) throws IOException {
        FastScanner in = new FastScanner();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        int n = in.nextInt();
        int q = in.nextInt();
        long[] initial = new long[n];
        for (int i = 0; i < n; i++) initial[i] = in.nextLong();
        SortedArray a = new SortedArray(initial);

        for (int i = 0; i < q; i++) {
            String command = in.next();
            switch (command) {
                case "ADD":
                    a.add(in.nextLong());
                    break;
                case "CONTAINS":
                    out.println(a.contains(in.nextLong()) ? "YES" : "NO");
                    break;
                case "REMOVE":
                    a.remove(in.nextLong());
                    break;
                case "COUNT_RANGE":
                    out.println(a.countRange(in.nextLong(), in.nextLong()));
                    break;
                case "PRINT":
                    a.print(out);
                    break;
                default:
                    throw new IllegalArgumentException(command);
            }
        }
        out.flush();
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

// Массив и все операции с ним находятся в отдельном классе.
class SortedArray {
    private long[] data;
    private int size;

    SortedArray(long[] initial) {
        size = initial.length;
        data = new long[Math.max(1, size)];
        System.arraycopy(initial, 0, data, 0, size);
        mergeSort(0, size, new long[size]);
    }

    // Сортировка исходных данных без встроенных сортировок.
    private void mergeSort(int left, int right, long[] temp) {
        if (right - left <= 1) return;
        int mid = left + (right - left) / 2;
        mergeSort(left, mid, temp);
        mergeSort(mid, right, temp);
        int i = left, j = mid, k = left;
        while (i < mid && j < right) {
            if (data[i] <= data[j]) temp[k++] = data[i++];
            else temp[k++] = data[j++];
        }
        while (i < mid) temp[k++] = data[i++];
        while (j < right) temp[k++] = data[j++];
        System.arraycopy(temp, left, data, left, right - left);
    }

    private int lowerBound(long x) {
        int left = 0, right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (data[mid] < x) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    private int upperBound(long x) {
        int left = 0, right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (data[mid] <= x) left = mid + 1;
            else right = mid;
        }
        return left;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            long[] larger = new long[data.length * 2];
            System.arraycopy(data, 0, larger, 0, size);
            data = larger;
        }
    }

    void add(long x) {
        int pos = lowerBound(x);
        ensureCapacity();
        for (int i = size; i > pos; i--) data[i] = data[i - 1];
        data[pos] = x;
        size++;
    }

    boolean contains(long x) {
        int pos = lowerBound(x);
        return pos < size && data[pos] == x;
    }

    void remove(long x) {
        int pos = lowerBound(x);
        if (pos == size || data[pos] != x) return;
        for (int i = pos; i < size - 1; i++) data[i] = data[i + 1];
        size--;
    }

    int countRange(long l, long r) {
        if (l > r) return 0;
        return upperBound(r) - lowerBound(l);
    }

    void print(PrintWriter out) {
        for (int i = 0; i < size; i++) {
            if (i > 0) out.print(" ");
            out.print(data[i]);
        }
        out.println();
    }
}
