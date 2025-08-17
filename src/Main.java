import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static String[] coduriFacultati = {
            "CSIE", "FABBV", "FABIZ", "CIG", "REI", "BT", "MK"
    };

    public static String[] programe = {
            "Statistica aplicata", "Business informational",
            "Securitate cibernetica",  "Criminalistica", "Finante corporative",
            "Retelistica", "Automatica si Calculatoare", "Dreptul afacerilor",
            "Photoshop", "Baze de date"
    };

    public static String[] numeCandidati = {
            "Ion Popescu", "Maria Ionescu", "Ana Popescu", "Oniceanu Georgiana", "Mara Ioana"
    };
    public static void scriere_BD() throws Exception {
        final String DB_URL = "jdbc:sqlite:programe_master.db";
        try (var conexiune = DriverManager.getConnection(DB_URL);
             var comanda = conexiune.createStatement()) {
            comanda.executeUpdate("CREATE TABLE IF NOT EXISTS ProgrameMaster(" +
                    "CodProgram INTEGER PRIMARY KEY, CodFacultate TEXT," +
                    "Denumire TEXT, NumarLocuri INTEGER)");
            comanda.executeUpdate("DELETE FROM ProgrameMaster");
            try(var inserari = conexiune.prepareStatement("INSERT INTO ProgrameMaster VALUES(?, ?, ?, ?)")){
                var random = new Random(42);
                for(int i = 0; i < 10; i++){
                    inserari.setInt(1, i+1);
                    int nrCod = random.nextInt(coduriFacultati.length);
                    inserari.setString(2, coduriFacultati[nrCod]);
                    inserari.setString(3, programe[i]);
                    inserari.setInt(4, random.nextInt(70));
                    inserari.executeUpdate();
                }
            }
        }
    }

    public static void scriere_JSON(String filePath, List<Candidat> candidati) throws Exception {
        var jsonCandidati = new JSONArray();
        for(var c: candidati){
            var jsonCandidat = new JSONObject();
            jsonCandidat.put("nume", c.getNume());
            var jsonOptiuni = new JSONArray();
            for(var t : c.getOptiuni()){
                var jsonOptiune = new JSONObject();
                jsonOptiune.put("codProgram", Integer.toString(t.getCodProgram()));
                jsonOptiune.put("punctaj", Double.toString(t.getPunctaj()));
                jsonOptiuni.put(jsonOptiune);
            }
            jsonCandidat.put("optiuni", jsonOptiuni);
            jsonCandidati.put(jsonCandidat);
        }
        try(var scriere = new PrintWriter(filePath)) {
            jsonCandidati.write(scriere, 3, 0);
        }
    }

    public static List<ProgramMaster> citireBD() throws Exception{
        List<ProgramMaster> programe = new ArrayList<>();
        final String DB_URL = "jdbc:sqlite:programe_master.db";
        try(var conexiune = DriverManager.getConnection(DB_URL);
            var comanda = conexiune.createStatement();
            var cursor = comanda.executeQuery("SELECT * FROM ProgrameMaster")
        ){
           while(cursor.next()){
               int cod = cursor.getInt(1);
               String codFacultate = cursor.getString(2);
               String denumire = cursor.getString(3);
               int nrLocuri = cursor.getInt(4);
               programe.add(new ProgramMaster(cod, codFacultate, denumire, nrLocuri));
           }
        }
        return programe;
    }
    public static void main(String[] args) throws Exception{
      scriere_BD();
      List<Candidat> candidati = new ArrayList<>();
      var random = new Random(42);
      for(int i = 0; i < 5; i++) {
          List<Optiune> optiuni = new ArrayList<>();
          int nrOptiuni = random.nextInt(10);
          for(int j = 0; j < nrOptiuni; j++)
          optiuni.add(new Optiune(1 + random.nextInt(10), random.nextDouble(10)));
          candidati.add(new Candidat(numeCandidati[i], optiuni));
      }
      scriere_JSON("candidati.json", candidati);
      var programe = citireBD();
        Collections.sort(programe);
        programe.forEach(System.out::println);
        candidati.stream().filter(s->s.getOptiuni().size() >= 3).sorted(Comparator.comparing(Candidat::getNume)).forEach(System.out::println);
        final String codCitit = new Scanner(System.in).nextLine();
        //programe.stream().filter(c->c.getCodFacultate().equals(codCitit)).collect(Collectors.groupingBy(ProgramMaster::getDenumire, candidati));
       var server = new Server();
       server.start();
        System.out.println("Asteptam client");
        Thread.sleep(1000);
        var codFacultate = new Scanner(System.in).nextLine();
        var client = new Client(codFacultate);
        client.start();
        server.join();
        client.join();

    }
}