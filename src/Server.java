import java.io.*;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.List;

public class Server extends Thread{
    public static final int PORT = 2939;
    @Override
    public void run(){
        try(var server = new ServerSocket(PORT)
        ) {
            System.out.println("Se asteapta o conexiune...");
            var client = server.accept();
            var afisareClient = new ObjectOutputStream(client.getOutputStream());
            var citireClient = new BufferedReader(new InputStreamReader(client.getInputStream()));
            System.out.println("S-a conectat clientul cu port: " + client.getLocalPort());
            String codFacultate = citireClient.readLine();
            var programe = Main.citireBD();
            List<ProgramMaster> programeCodClient = new ArrayList<>();
            for (var program : programe)
                if (program.getCodFacultate().equals(codFacultate)) {
                    programeCodClient.add(program);
                }
            afisareClient.writeObject(programeCodClient);
            System.out.println("Gata! Incheiem conexiunea.");
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
