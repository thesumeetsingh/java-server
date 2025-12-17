package SingleThreaded;


import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
public class Server{


    public void run() throws Exception {
        int port = 8180;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);

        while (true){
            try{
                System.out.println("Waiting for client on port " +port);
                Socket clientSocket = socket.accept();
                System.out.println("Server connected to client on "+clientSocket.getRemoteSocketAddress());

                PrintWriter toClient=new PrintWriter(clientSocket.getOutputStream(), true);

                BufferedReader fromClient=new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

   

                String line=fromClient.readLine();
                System.out.println("message from the client is : "+line);
                toClient.println("Hello from server...");

                fromClient.close();
                toClient.close();
                clientSocket.close();

            }catch (Exception e){
                e.printStackTrace();
                System.out.println("Socket timed out");
            }
        
        }



    }

    public static void main(String args[]){

        Server server=new Server();

        try{
            server.run();
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}