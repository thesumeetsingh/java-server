package MultiThreaded;

import java.io.*;
import java.util.function.Consumer;
import java.net.*;
public class Server {
    

    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{
            try{
                PrintWriter toClient=new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader fromClient=new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                String line=fromClient.readLine();
                System.out.println("message from the client is : "+line);
                toClient.println("Hello from server...");
                fromClient.close();
                toClient.close();
                clientSocket.close();
            } catch (Exception e){
                e.printStackTrace();
            }
        };
    }

    public static void main(String args[]){
        Server server=new Server();
        int port=8180;
        try{
            ServerSocket serverSocket=new ServerSocket(port);
            serverSocket.setSoTimeout(10000);
            while(true){
            try{
                System.out.println("waiting for client on port  "+port);
                
                Socket acceptedSocket=serverSocket.accept();
                System.out.println("Server connected to client on "+acceptedSocket.getRemoteSocketAddress());
                Thread thread=new Thread(()->server.getConsumer().accept(acceptedSocket));
                thread.start();
            }catch(Exception e){
                e.printStackTrace();
                System.out.println("Socket timed out");

        }
        
        
    }
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Could not start server on port "+port);
            return;
        }
        
  
        
}
}
