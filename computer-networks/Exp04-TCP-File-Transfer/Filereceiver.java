import java.io.*;
import java.net.*;

public class Filereceiver {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("127.0.0.1", 7777);
        if (s.isConnected()) {
            System.out.println("Connected to server");
        }

        FileOutputStream fout = new FileOutputStream("Receive.txt");
        DataInputStream din = new DataInputStream(s.getInputStream());

        int r;
        while ((r = din.read()) != -1) {
            fout.write(r);
        }

        System.out.println("File received and saved to Receive.txt");
        fout.close();
        din.close();
        s.close();
    }
}
