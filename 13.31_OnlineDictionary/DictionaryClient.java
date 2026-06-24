import java.net.Socket;
import java.io.*;
import java.util.Scanner;

public class DictionaryClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8000)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a word to search: ");
            String word = scanner.nextLine();

            out.println(word);

            String meaning = in.readLine();
            System.out.println("Meaning: " + meaning);

        } catch (IOException ex) {
            System.out.println("Client error: " + ex.getMessage());
        }
    }
}