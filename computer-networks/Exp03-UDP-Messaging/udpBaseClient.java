import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class udpBaseClient {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getLocalHost();

        System.out.println("UDP Client ready (type 'tata' to quit)");

        while (true) {
            String inp = sc.nextLine();
            byte[] buf = inp.getBytes();
            DatagramPacket dpSend = new DatagramPacket(buf, buf.length, ip, 1234);
            ds.send(dpSend);

            if (inp.equals("tata")) {
                break;
            }
        }
        ds.close();
        sc.close();
    }
}
