import java.io.*;
import java.util.*;

public class arp_rarp {
    private static final String[] COMMAND = {"arp", "-a"};

    public static void getARPTable(String[] cmd) throws Exception {
        File fp = new File("ARPTable.txt");
        FileWriter fw = new FileWriter(fp);
        BufferedWriter bw = new BufferedWriter(fw);
        Process p = Runtime.getRuntime().exec(cmd);
        Scanner s = new Scanner(p.getInputStream()).useDelimiter("\\A");
        while (s.hasNext()) {
            bw.write(s.next());
        }
        s.close();
        bw.close();
        fw.close();
    }

    public static void findMAC(String ip) throws Exception {
        File fp = new File("ARPTable.txt");
        FileReader fr = new FileReader(fp);
        BufferedReader br = new BufferedReader(fr);
        String line;
        while ((line = br.readLine()) != null) {
            if (line.contains(ip)) {
                System.out.println("Internet Address      Physical Address      Type");
                System.out.println(line);
                break;
            }
        }
        if (line == null) {
            System.out.println("Not found");
        }
        br.close();
        fr.close();
    }

    public static void findIP(String mac) throws Exception {
        File fp = new File("ARPTable.txt");
        FileReader fr = new FileReader(fp);
        BufferedReader br = new BufferedReader(fr);
        String line;
        while ((line = br.readLine()) != null) {
            if (line.contains(mac)) {
                System.out.println("Internet Address      Physical Address      Type");
                System.out.println(line);
                break;
            }
        }
        if (line == null) {
            System.out.println("Not found");
        }
        br.close();
        fr.close();
    }

    public static void main(String[] args) throws Exception {
        getARPTable(COMMAND);
        Scanner s = new Scanner(System.in);

        System.out.println("ARP Protocol");
        System.out.print("Enter IP Address: ");
        String ip = s.nextLine();
        findMAC(ip);

        System.out.println("RARP Protocol");
        System.out.print("Enter MAC Address: ");
        String mac = s.nextLine();
        findIP(mac);

        s.close();
    }
}
