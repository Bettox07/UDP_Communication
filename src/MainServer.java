import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainServer {
    public static void main(String[] args) {

        try {
            DatagramSocket ds = new DatagramSocket(4200);
            System.out.println("Server avviato sulla porta 4200");

            byte[] bufferIn;

            while (true) {

                bufferIn = new byte[256];

                DatagramPacket inPacket = new DatagramPacket(bufferIn, bufferIn.length);

                ds.receive(inPacket);

                InetAddress clientAddress = inPacket.getAddress();
                int clientPort = inPacket.getPort();

                String messageIn = new String(inPacket.getData(), 0, inPacket.getLength());

                System.out.println("CLIENT " + clientAddress + ":" + clientPort + " > " + messageIn);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}