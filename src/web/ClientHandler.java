package web;

import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket client) {
        socket = client;
    }

    @Override
    public void run() {
//        boolean exit = false;
        try
                (InputStream inputStream = socket.getInputStream();
                 OutputStream outputStream = socket.getOutputStream()) {
            PrintWriter printWriter = new PrintWriter(outputStream, true);
//            printWriter.println("Hello From Server");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String request = bufferedReader.readLine();
            System.out.println(request);

            //Ответ от сервера. Работу с telnet закомментил
            String answer = "Hello";
            printWriter.println("HTTP/1.1 200 OK");
            printWriter.println("Content-Type: text/html; charset=UTF-8");
            printWriter.println("Content-Length: " + answer.length());
            printWriter.println();
            printWriter.println(answer);

            //Исключаем пока вывод рецептов и стока по запросу
//            while (!exit) {
//                if (request != null) {
//                    switch (request) {
//                        case "receipts":
////                           Map<String, List<Ingredient>> all = AddReceipts.loadReceiptsMap();
//                            List<String> all = ReciptsWeb.getAllReceipts();
//                            printWriter.println(all);
//                            break;
//
//                        case "stock":
//                            List<String> allStock = StockWeb.getStock();
//                            printWriter.println(allStock);
//                            break;
//                        case "exit":
//                            printWriter.println("Goodbye");
//                            exit = true;
//                            break;
//                        default:
//                            printWriter.println("Введите receipts для получения рецептов или stock для получения остатков");
//                    }
//                }
//            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

