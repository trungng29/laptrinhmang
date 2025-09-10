package ptit.laptrinhmang.tcp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class bzbmMRLa {
    public static void main(String[] args) {
        final String server = "203.162.10.109";
        final int port = 2206;
        final String msv = "B22DCDT321";
        final String qCode = "bzbmMRLa";

        try (
                Socket socket = new Socket(server, port);
                InputStream in = socket.getInputStream();
                OutputStream out = socket.getOutputStream();
        ) {

            // a. Gửi studentCode;qCode
            String request = msv + ";" + qCode + "\n";
            out.write(request.getBytes());
            out.flush();

            // b. Nhận toàn bộ dữ liệu
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
                if (bytesRead < buffer.length) break;
            }

            String response = baos.toString().trim();
            System.out.println("Received: " + response);

            // Chuyển dữ liệu thành mảng long
            String[] parts = response.split(",");
            int n = parts.length;
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = Long.parseLong(parts[i].trim());
            }

            // Tính tổng toàn bộ
            long totalSum = 0;
            for (long x : arr) totalSum += x;

            // c. Tìm vị trí có độ lệch nhỏ nhất
            long sumLeft = 0;
            int bestPos = 0; // 0-based
            long bestLeft = 0, bestRight = totalSum, bestDiff = Math.abs(totalSum);

            for (int i = 0; i < n; i++) {
                sumLeft += arr[i];
                long sumRight = totalSum - sumLeft;
                long diff = Math.abs(sumLeft - sumRight);

                if (diff < bestDiff) {
                    bestDiff = diff;
                    bestPos = i;
                    bestLeft = sumLeft;
                    bestRight = sumRight;
                }
            }

            // Gửi kết quả (vị trí 1-based)
            String result = (bestPos + 1) + "," + bestLeft + "," + bestRight + "," + bestDiff + "\n";
            out.write(result.getBytes());
            out.flush();
            System.out.println("Sent: " + result.trim());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
