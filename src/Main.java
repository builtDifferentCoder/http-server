import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Date;


public class Main {
    public static ServerSocket serverSocket() throws IOException {
        return new ServerSocket(8000);
    }

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = serverSocket()) {
            System.out.println("Server is listening on port 8000");
            while (true) {
                Socket client = server.accept();

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(client.getInputStream()));

                String line;
                while ((line = reader.readLine()) != null && !line.isEmpty()) {
                    System.out.println(line);
                    line = reader.readLine();
                }
                Date date = new Date();
                String json = "{"
                        + "\"status\":200,"
                        + "\"content\":\"Response sent successfully to the server.\","
                        + "\"message\":\"I hope you are feeling okay\","
                        + "\"Date\":\"" + date.toString() + "\""
                        + "}";
                String httpResponse = "HTTP/1.1 200 OK\r\n" + "Content-type" +
                        ":application/json\r\n" + "Content-length:" +
                        json.getBytes(StandardCharsets.UTF_8).length + "\r\n" +
                        "\r\n"+
                        json;
                OutputStream output = client.getOutputStream();
                output.write(httpResponse.getBytes(StandardCharsets.UTF_8));
                output.flush();
            }
        }

    }
}