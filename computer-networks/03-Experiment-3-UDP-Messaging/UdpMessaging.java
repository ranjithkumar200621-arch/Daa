import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UdpMessaging {
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "127.0.0.1";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 1234;
        if (mode.equalsIgnoreCase("server")) {
            byte[] buffer = new byte[2048];
            try (DatagramSocket socket = new DatagramSocket(port)) {
                System.out.println("Listening on UDP " + port);
                while (true) {
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);
                    String message = new String(packet.getData(), packet.getOffset(),
                            packet.getLength(), StandardCharsets.UTF_8);
                    System.out.println(packet.getAddress() + ": " + message);
                    if (message.equalsIgnoreCase("tata")) break;
                }
            }
        } else {
            InetAddress address = InetAddress.getByName(host);
            try (DatagramSocket socket = new DatagramSocket(); Scanner keyboard = new Scanner(System.in)) {
                System.out.println("Enter messages; tata ends the session.");
                while (keyboard.hasNextLine()) {
                    String message = keyboard.nextLine();
                    byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
                    socket.send(new DatagramPacket(bytes, bytes.length, address, port));
                    if (message.equalsIgnoreCase("tata")) break;
                }
            }
        }
    }
}
