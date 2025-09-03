package mxjk.bio;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * @author MXJK
 * @version 1.0
 */
public class BioServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("server started...");
        while(true) {
            Socket accept = serverSocket.accept();
            System.out.println("client connected: " + accept.getRemoteSocketAddress());
            InputStream inputStream = accept.getInputStream();
            byte[] buffer = new byte[1024];
            int length;
            while((length = inputStream.read(buffer)) != -1) {
                String message = new String(buffer, 0, length);
                System.out.println(message);
            }
            System.out.println("disconnect!");
        }

    }
}
