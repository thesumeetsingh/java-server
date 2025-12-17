package SingleThreaded;


import java.net.*;
import java.io.*;

public class Client {
public void run()throws Exception{
    InetAddress address=InetAddress.getByName("localhost");
    int port=8180;

    Socket socket=new Socket(address, port);
    PrintWriter toSocket=new PrintWriter(socket.getOutputStream(), true);
    BufferedReader fromSocket=new BufferedReader(new InputStreamReader(socket.getInputStream()));

    toSocket.println("Hello from the client...");
    String line=fromSocket.readLine();
    System.out.println("reply from the server: "+line);
    fromSocket.close();
    toSocket.close();
    socket.close();

}
    

    public static void main(String args[]){

        Client client=new Client();
        try{
            client.run();
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
