import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket sersock = new ServerSocket(3000);
        System.out.println("Server ready");
        Socket sock = sersock.accept();

        OutputStream ostream = sock.getOutputStream();
        PrintWriter pwrite = new PrintWriter(ostream, true);
        InputStream istream = sock.getInputStream();
        BufferedReader receiveRead = new BufferedReader(new InputStreamReader(istream));

        String fun;
        int a, b, c;

        while (true) {
            fun = receiveRead.readLine();
            if (fun == null) {
                break;
            }
            System.out.println("Operation : " + fun);

            a = Integer.parseInt(receiveRead.readLine());
            System.out.println("Parameter 1 : " + a);

            b = Integer.parseInt(receiveRead.readLine());
            System.out.println("Parameter 2 : " + b);

            if (fun.equals("add")) {
                c = a + b;
                System.out.println("Addition = " + c);
                pwrite.println("Addition = " + c);
            } else if (fun.equals("sub")) {
                c = a - b;
                System.out.println("Subtraction = " + c);
                pwrite.println("Subtraction = " + c);
            } else if (fun.equals("mul")) {
                c = a * b;
                System.out.println("Multiplication = " + c);
                pwrite.println("Multiplication = " + c);
            } else if (fun.equals("div")) {
                if (b == 0) {
                    System.out.println("Division by zero error");
                    pwrite.println("Error: Cannot divide by zero");
                } else {
                    c = a / b;
                    System.out.println("Division = " + c);
                    pwrite.println("Division = " + c);
                }
            } else {
                pwrite.println("Invalid operation: " + fun);
            }
            System.out.flush();
        }

        sock.close();
        sersock.close();
    }
}
