import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class ArpRarpLookup {
    public static void main(String[] args) throws Exception {
        Process process = new ProcessBuilder("arp", "-a").redirectErrorStream(true).start();
        StringBuilder table = new StringBuilder();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = in.readLine()) != null) table.append(line).append(System.lineSeparator());
        }
        if (process.waitFor() != 0) throw new IOException("arp -a failed");
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Local ARP cache lookup. Enter an IP or MAC address:");
            String query = input.nextLine().toLowerCase(Locale.ROOT);
            boolean found = false;
            for (String line : table.toString().split("\\R")) {
                if (line.toLowerCase(Locale.ROOT).contains(query)) {
                    System.out.println(line);
                    found = true;
                }
            }
            if (!found) System.out.println("No matching local ARP-cache entry.");
        }
    }
}
