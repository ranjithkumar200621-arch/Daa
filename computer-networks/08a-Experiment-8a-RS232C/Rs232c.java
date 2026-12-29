import java.io.OutputStream;
import javax.comm.CommPortIdentifier;
import javax.comm.SerialPort;

public class Rs232c {
    public static void main(String[] args) {
        try {
            CommPortIdentifier ports = CommPortIdentifier.getPortIdentifier("COM1");
            SerialPort port = (SerialPort) ports.open("RS232C", 1000);
            port.setSerialPortParams(9600, SerialPort.DATABITS_8,
                    SerialPort.STOPBITS_1, SerialPort.PARITY_NONE);
            port.setFlowControlMode(SerialPort.FLOWCONTROL_NONE);
            try (OutputStream out = port.getOutputStream()) {
                out.write("Transferred".getBytes());
                out.flush();
            } finally { port.close(); }
        } catch (Exception e) { System.err.println("Error: " + e.getMessage()); }
    }
}
