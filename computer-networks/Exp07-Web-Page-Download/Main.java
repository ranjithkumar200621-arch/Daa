import java.io.*;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class Main {
    public static void DownloadWebPage(String webpage) {
        try {
            URL url = URI.create(webpage).toURL();
            BufferedReader readr = new BufferedReader(new InputStreamReader(url.openStream()));
            BufferedWriter writer = new BufferedWriter(new FileWriter("Data.html"));

            String line;
            while ((line = readr.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            readr.close();
            writer.close();
            System.out.println("Successfully Downloaded to Data.html");
        } catch (MalformedURLException mue) {
            System.out.println("Malformed URL Exception raised");
        } catch (IOException ie) {
            System.out.println("IOException raised: " + ie.getMessage());
        }
    }

    public static void main(String[] args) throws IOException {
        String url = "https://www.drmgrdu.ac.in/contact.php";
        DownloadWebPage(url);
    }
}
