import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class MulticastChat {
    private static volatile boolean finished;
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Usage: java MulticastChat <multicast-group> <port>");
            System.exit(2);
        }
        InetAddress group = InetAddress.getByName(args[0]);
        int port = Integer.parseInt(args[1]);
        if (!group.isMulticastAddress()) throw new IllegalArgumentException("Address must be multicast");
        try (MulticastSocket socket = new MulticastSocket(port); Scanner input = new Scanner(System.in)) {
            socket.joinGroup(group);
            Thread reader = new Thread(() -> receive(socket), "multicast-reader");
            reader.setDaemon(true); reader.start();
            System.out.print("Name: "); String name = input.nextLine();
            System.out.println("Type Exit to leave.");
            while (input.hasNextLine()) {
                String line = input.nextLine();
                if (line.equalsIgnoreCase("Exit")) break;
                byte[] data = (name + ": " + line).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(data, data.length, group, port));
            }
            finished = true; socket.leaveGroup(group);
        }
    }
    private static void receive(MulticastSocket socket) {
        byte[] buffer = new byte[2048];
        while (!finished) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                System.out.println(new String(packet.getData(), packet.getOffset(),
                        packet.getLength(), StandardCharsets.UTF_8));
            } catch (IOException e) { if (!finished) System.err.println(e.getMessage()); return; }
        }
    }
}
