import menus.MainMenu;
import web.ClientHandler;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {

//        new MainMenu().mainMenu();
        Thread serverThread = new Thread(() -> {
            try
                    (ServerSocket serverSocket = new ServerSocket(8080)) {
                System.out.println("Server started");
                while (true) {
                    Socket client = serverSocket.accept();
                    Thread thread = new Thread(new ClientHandler(client));
                    thread.start();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        serverThread.start();


//        Receipts.receipts.put("Мохито", asList(new Ingredient("Вода", 2)));
//        Stock.stock.put("Вода", 100);
        new MainMenu().mainMenu();
    }
}