package ptit.laptrinhmang.tcp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class qtj7XVfN {
    public static void main(String[] args) {
        final String server = "203.162.10.109";
        final int port = 2206;
        final String msv = "B22DCDT321";
        final String qCode = "qtj7XVfN";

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


            String[] parts = response.split(",");
            int[] arr = new int[parts.length];
            int sum = 0;
            for (int i = 0; i < parts.length; i++) {
                arr[i] = Integer.parseInt(parts[i].trim());
                sum += arr[i];
            }

            double average = (double) sum / arr.length;
            double target = 2 * average;

            int num1 = arr[0], num2 = arr[1];
            double bestDiff = Math.abs((arr[0] + arr[1]) - target);

            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    double diff = Math.abs((arr[i] + arr[j]) - target);
                    if (diff < bestDiff) {
                        bestDiff = diff;
                        num1 = arr[i];
                        num2 = arr[j];
                    }
                }
            }

            if (num1 > num2) {
                int tmp = num1;
                num1 = num2;
                num2 = tmp;
            }

            String result = num1 + "," + num2 + "\n";

            out.write(result.getBytes());
            out.flush();
            System.out.println("Sent: " + result.trim());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
