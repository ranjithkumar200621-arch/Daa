import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class udpBaseServer {
    public static void main(String[] args) throws IOException {
        DatagramSocket ds = new DatagramSocket(1234);
        byte[] receive = new byte[65535];
        DatagramPacket dpReceive;

        System.out.println("UDP Server started on port 1234");

        while (true) {
            dpReceive = new DatagramPacket(receive, receive.length);
            ds.receive(dpReceive);
            String msg = data(receive).toString();
            System.out.println("Client:- " + msg);

            if (msg.equals("tata")) {
                System.out.println("Client sent tata.... EXITING");
                break;
            }
            receive = new byte[65535];
        }
        ds.close();
    }

    public static StringBuilder data(byte[] a) {
        if (a == null) return null;
        StringBuilder ret = new StringBuilder();
        int i = 0;
        while (i < a.length && a[i] != 0) {
            ret.append((char) a[i]);
            i++;
        }
        return ret;
    }
}
