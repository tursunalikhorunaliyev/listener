import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class Main {
    public static void main(String[] args) throws IOException, LineUnavailableException {

        MulticastSocket socket = new MulticastSocket(4446);
        InetAddress group = InetAddress.getByName("230.0.0.1");

        socket.joinGroup(group);

        AudioFormat format = new AudioFormat(44100, 16,2, true, false);
        SourceDataLine line = AudioSystem.getSourceDataLine(format);

        line.open();
        line.start();

        byte[] buffer = new byte[1024];

        System.out.println("Tuning into frequency");

        while (true){
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            line.write(packet.getData(), 0, packet.getLength());
        }
    }
}