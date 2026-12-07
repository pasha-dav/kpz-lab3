package task1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Читає матрицю з файлу порядково
public class MatrixReader implements AutoCloseable {
    private final BufferedReader reader;

    public MatrixReader(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));
    }

    public int[][] read() throws IOException {
        List<int[]> rows = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            int[] row = new int[parts.length];
            for (int j = 0; j < parts.length; j++) {
                row[j] = Integer.parseInt(parts[j]);
            }
            rows.add(row);
        }
        return rows.toArray(new int[0][]);
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}