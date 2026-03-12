import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainClient {

    public static void main(String[] args) {

        try {

            DatagramSocket ds = new DatagramSocket();

            String messaggio = "Benvenuto server!";

            byte[] bufferOut = messaggio.getBytes();

            InetAddress serverAddress = InetAddress.getByName("localhost");

            DatagramPacket outPacket =
                    new DatagramPacket(bufferOut, bufferOut.length, serverAddress, 4000);

            ds.send(outPacket);

            System.out.println("Messaggio inviato al server");

            ds.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}