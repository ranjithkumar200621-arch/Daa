import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class WebPageDownload {
    public static void main(String[] args) throws IOException {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: java WebPageDownload <http(s)-url> [output-file]");
            System.exit(2);
        }
        String output = args.length == 2 ? args[1] : "Data.html";
        try (InputStream in = URI.create(args[0]).toURL().openStream();
             Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8);
             Writer writer = new OutputStreamWriter(new FileOutputStream(output), StandardCharsets.UTF_8)) {
            reader.transferTo(writer);
        }
        System.out.println("Saved page to " + output);
    }
}
