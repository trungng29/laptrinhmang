package ptit.laptrinhmang.tcp;

import java.io.*;
import java.net.Socket;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class m9sfsOK7 {
    public static void main(String[] args) {
        final int port = 2208;
        final String server = "203.162.10.109";
        final String msv = "B22DCDT321";
        final String qCode = "ptit.laptrinhmang.tcp.m9sfsOK7";

        try (Socket socket = new Socket(server, port);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));) {

            String request = msv + ";" + qCode;
            writer.write(request);
            writer.newLine();
            writer.flush();

            String response = reader.readLine();
            String[] words = response.split("\\s+");

            List<String> wordList = Arrays.asList(words);
            wordList.sort(Comparator.comparingInt(String::length));

            String result = String.join(", ", wordList);

            writer.write(result);
            writer.newLine();
            writer.flush();

        } catch (IOException e) {
            throw new RuntimeException(e);
        } {

        }
    }
}