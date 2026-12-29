import java.io.*;
import java.util.*;

public class PhoneDirectory {
    private Map<String, String> pbMap = new HashMap<>();

    public PhoneDirectory(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] info = line.split(" +", 2);
                if (info.length == 2) {
                    pbMap.put(info[0], info[1]);
                }
            }
        } catch (Exception exc) {
            exc.printStackTrace();
            System.exit(1);
        }
    }

    public String getPhoneNumber(String name) {
        return pbMap.get(name);
    }

    public boolean addPhoneNumber(String name, String num) {
        if (pbMap.containsKey(name)) return false;
        pbMap.put(name, num);
        return true;
    }

    public boolean replacePhoneNumber(String name, String num) {
        if (!pbMap.containsKey(name)) return false;
        pbMap.put(name, num);
        return true;
    }
}
