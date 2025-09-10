package ptit.laptrinhmang.tcp;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class jmOUUaCh {
    public static void main(String[] args) {
        final String server = "203.162.10.109";
        final int port = 2206;
        final String msv = "B22DCDT321";
        final String qCode = "jmOUUaCh";

        try(
                Socket socket = new Socket(server, port);
                InputStream in = socket.getInputStream();
                OutputStream out = socket.getOutputStream();
                ) {

            String request = msv + ";" + qCode + "\n";
            out.write(request.getBytes());
            out.flush();

            System.out.println(in.read());

            byte[] buffer = new byte[1024];
            int bytesRead = in.read(buffer);

            // Bytes -> String
            String response = new String(buffer, 0, bytesRead).trim();

            String[] nums = response.split("\\|");
            int sum = 0;
            for (String num : nums) {
                sum += Integer.parseInt(num.trim());
            }

            String ans = sum + "\n";
            out.write(ans.getBytes());
            out.flush();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
