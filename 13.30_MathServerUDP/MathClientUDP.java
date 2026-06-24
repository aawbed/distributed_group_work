import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.io.IOException;
import java.util.Scanner;

public class MathClientUDP {
    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress serverAddress = InetAddress.getByName("localhost");
            int serverPort = 8000;

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter expression (e.g. 5 + 3): ");
            String expression = scanner.nextLine();

            byte[] sendBuffer = expression.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                sendBuffer, sendBuffer.length, serverAddress, serverPort);
            socket.send(sendPacket);

            byte[] receiveBuffer = new byte[100];
            DatagramPacket receivePacket =
                new DatagramPacket(receiveBuffer, receiveBuffer.length);
            socket.receive(receivePacket);

            String result = new String(
                receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Result from server: " + result);

        } catch (IOException ex) {
            System.out.println("Client error: " + ex.getMessage());
        }
    }
}