package ptit.laptrinhmang.tcp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class zjSU3naG {
    public static void main(String[] args) {
        final String server = "203.162.10.109";
        final int port = 2206;
        final String msv = "B22DCDT321";
        final String qCode = "zjSU3naG";

        try (
                Socket socket = new Socket(server, port);
                InputStream in = socket.getInputStream();
                OutputStream out = socket.getOutputStream();
        ) {

            String request = msv + ";" + qCode + "\n";
            out.write(request.getBytes());
            out.flush();


            byte[] buffer = new byte[1024];
            int bytesRead = in.read(buffer);
            String response = new String(buffer, 0, bytesRead).trim();
            System.out.println("Received: " + response);

            String[] nums = response.split(",");
            int sumPrimes = 0;
            for (String numStr : nums) {
                int n = Integer.parseInt(numStr.trim());
                if (isPrime(n)) {
                    sumPrimes += n;
                }
            }

            String result = sumPrimes + "\n";
            out.write(result.getBytes());
            out.flush();
            System.out.println("Sent: " + result.trim());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
