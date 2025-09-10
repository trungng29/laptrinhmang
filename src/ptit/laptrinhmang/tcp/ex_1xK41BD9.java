package ptit.laptrinhmang.tcp;

import java.io.*;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

public class ex_1xK41BD9 {
    public static void main(String[] args) {
        final String server = "203.162.10.109";
        final int port = 2208;
        final String msv = "B22DCDT321";
        final String qCode = "1xK41BD9";

        try (
                Socket socket = new Socket(server, port);
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        ) {
            // a. Gửi request
            String request = msv + ";" + qCode;
            writer.write(request);
            writer.newLine();
            writer.flush();

            // b. Nhận response
            String response = reader.readLine();
            System.out.println("Received: " + response);

            String[] words = response.split("\\s+");
            List<String> list = Arrays.asList(words);

            // c. Đảo ngược + RLE cho từng từ
            StringBuilder processed = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                String reversed = new StringBuilder(list.get(i)).reverse().toString();
                String rle = encodeRLE(reversed);
                processed.append(rle);
                if (i < list.size() - 1) {
                    processed.append(" ");
                }
            }

            // Gửi kết quả lên server
            writer.write(processed.toString());
            writer.newLine();
            writer.flush();
            System.out.println("Sent: " + processed);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Hàm nén RLE: ví dụ "aabb" -> "a2b2"
    private static String encodeRLE(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1));
                if (count > 1) {
                    sb.append(count);
                }
                count = 1;
            }
        }
        return sb.toString();
    }
}
