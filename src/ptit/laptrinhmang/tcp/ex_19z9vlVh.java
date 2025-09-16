package ptit.laptrinhmang.tcp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class ex_19z9vlVh {
    public static void main(String[] args) {
        final int port = 2207;
        final String server = "203.162.10.109";
        final String msv = "B22DCDT321";
        final String qCode = "19z9vlVh";

        try (
                Socket socket = new Socket(server, port);
                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                ) {
            String response = msv + ";" + qCode;

            out.writeUTF(response);
            out.flush();

            int result = in.readInt();
            String octal = Integer.toOctalString(result).toUpperCase();
            String hex = Integer.toHexString(result).toUpperCase();

            out.writeUTF(octal + ";" + hex);
//            out.writeUTF(hex);
            out.flush();

            System.out.println(octal + " " + hex);

            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
