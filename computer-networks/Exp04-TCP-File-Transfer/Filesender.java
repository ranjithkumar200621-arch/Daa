import java.io.*;
import java.net.*;

public class Filesender {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(7777);
        System.out.println("Server waiting on port 7777...");
        Socket s = ss.accept();
        System.out.println("Connected...");

        FileInputStream fin = new FileInputStream("send.txt");
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        int r;
        while ((r = fin.read()) != -1) {
            dout.write(r);
        }

        System.out.println("File transfer completed");
        fin.close();
        dout.close();
        s.close();
        ss.close();
    }
}
