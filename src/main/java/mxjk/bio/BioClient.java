package mxjk.bio;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * @author MXJK
 * @version 1.0
 */
public class BioClient {
    public static void main(String[] args) throws IOException, InterruptedException {
        Thread tom = new Thread(() -> {
            try {
                sendHello();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        },"tom");

        Thread jerry = new Thread(() -> {
            try {
                sendHello();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        },"jerry");

        tom.start();
        jerry.start();
        tom.join();
        jerry.join();

    }

    public static void sendHello() throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress("localhost",9090));
        OutputStream outputStream = socket.getOutputStream();
        for (int i = 0; i < 10; i++) {
            outputStream.write((Thread.currentThread().getName() + "hello" + i).getBytes());
            outputStream.flush();
        }
        socket.close();
    }
}
