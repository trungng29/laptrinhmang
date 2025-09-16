package ptit.laptrinhmang.tcp;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class ex_0BEpZSQV {
    public static void main(String[] args) {
        final int port = 2209;
        final String server = "203.162.10.109";
        final String msv = "B22DCDT321";
        final String qCode = "0BEpZSQV";

        try (
                Socket socket = new Socket(server, port);

                ) {

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
