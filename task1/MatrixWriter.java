package task1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

// Відповідає тільки за запис готової матриці у файл
public class MatrixWriter implements AutoCloseable {
    private final BufferedWriter writer;

    public MatrixWriter(String fileName) throws IOException {
        writer = new BufferedWriter(new FileWriter(fileName));
    }

    public void write(int[][] matrix) throws IOException {
        for (int[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                if (j > 0) {
                    writer.write(" ");
                }
                writer.write(String.valueOf(row[j]));
            }
            writer.newLine();
        }
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}