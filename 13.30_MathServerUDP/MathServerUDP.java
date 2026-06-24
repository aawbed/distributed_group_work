import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.io.IOException;

public class MathServerUDP {
    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(8000)) {
            System.out.println("Math server started on port 8000...");

            byte[] receiveBuffer = new byte[100];

            while (true) {
                DatagramPacket receivePacket =
                    new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(receivePacket);

                String request = new String(
                    receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received request: " + request);

                String[] tokens = request.trim().split("\\s+");
                double num1 = Double.parseDouble(tokens[0]);
                String operator = tokens[1];
                double num2 = Double.parseDouble(tokens[2]);

                double result = switch (operator) {
                    case "+" -> num1 + num2;
                    case "-" -> num1 - num2;
                    case "*" -> num1 * num2;
                    case "/" -> num1 / num2;
                    default -> Double.NaN;
                };

                String response = String.valueOf(result);
                byte[] sendBuffer = response.getBytes();

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                DatagramPacket sendPacket = new DatagramPacket(
                    sendBuffer, sendBuffer.length, clientAddress, clientPort);
                socket.send(sendPacket);

                System.out.println("Sent result: " + response);
            }
        } catch (IOException ex) {
            System.out.println("Server error: " + ex.getMessage());
        }
    }
}