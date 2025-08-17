import java.io.*;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;

public class Client extends Thread{
    private String codFacultate; // Atribut pentru a primi codul de la programul principal

    public Client(String codFacultate) {
        this.codFacultate = codFacultate;
    }
    @Override
    public void run() {
        try (var client = new Socket("localhost", Server.PORT);
        ) {
            var citireServer = new ObjectInputStream(client.getInputStream());
            var scriereServer = new PrintWriter(client.getOutputStream(), true);
            var scanner = new Scanner(System.in);
            System.out.println("Introduceti codul facultatii: ");
            String cod = scanner.nextLine();
            scriereServer.println(cod);
            System.out.println("Asteptam raspunsul de la server..");
            var programe = (List<ProgramMaster>) citireServer.readObject();
            if (programe == null) System.out.println("Eroare: nu au putut fi transmise programele de la server!");
            else programe.forEach(System.out::println);
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
