package task10;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileProcessor {

    public static long countErrors(String path) throws Exception {

        try (BufferedReader reader = openUtf8WithBom(path)) {

            return reader.lines()
                    .filter(line -> line.contains("ERROR"))
                    .count();
        }
    }

    private static BufferedReader openUtf8WithBom(String path) throws Exception {

        InputStream is = new FileInputStream(path);
        PushbackInputStream pb = new PushbackInputStream(is, 3);

        byte[] bom = new byte[3];
        int n = pb.read(bom, 0, bom.length);

        if (!(n == 3 &&
                bom[0] == (byte) 0xEF &&
                bom[1] == (byte) 0xBB &&
                bom[2] == (byte) 0xBF)) {

            if (n > 0) pb.unread(bom, 0, n);
        }

        return new BufferedReader(
                new InputStreamReader(pb, StandardCharsets.UTF_8));
    }
}
