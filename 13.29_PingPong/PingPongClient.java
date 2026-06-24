import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class PingPongClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8000)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter message to send to server: ");
            String message = scanner.nextLine();

            out.println(message);

            if (message.equalsIgnoreCase("ping")) {
                String response = in.readLine();
                System.out.println("Server replied: " + response);
            } else {
                System.out.println("Message sent. Server will drop it silently.");
            }

        } catch (IOException ex) {
            System.out.println("Client error: " + ex.getMessage());
        }
    }
}