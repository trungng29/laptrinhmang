package ptit.laptrinhmang.tcp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class n2W72WPo {
    public static void main(String[] args) {
        final int port = 2207;
        final String server = "203.162.10.109";
        final String msv = "B22DCDT321";
        final String qCode = "n2W72WPo";

        try (
                Socket socket = new Socket(server, port);
                DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
                DataInputStream din = new DataInputStream(socket.getInputStream());
                ) {
            String request = msv + ";" + qCode;
            dout.writeUTF(request);
            dout.flush();
            System.out.println("Đã gửi request: " + request);

            int a = din.readInt();
            int b = din.readInt();

            int sum = a + b;
            int product = a * b;

            dout.writeInt(sum);
            dout.writeInt(product);

            dout.flush();

            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
