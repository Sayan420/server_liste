import java.io.*;
import java.net.*;
import java.util.*;

public class MioThread extends Thread {
    Socket socket;

    private static final ArrayList<String> lista1 = new ArrayList<>(Arrays.asList(
            "Marco Rossi", "Ivan Bruno", "Giulia Neri", "Luca Bianchi", "Sara Galli"));

    private static final ArrayList<String> lista2 = new ArrayList<>(Arrays.asList(
            "Ciccio Bello", "Francesca Pini", "Giorgio Verdi", "Marta Lodi", "Claudio Benvenuti", "Pippo Baudo"));

    private static final ArrayList<String> lista3 = new ArrayList<>(Arrays.asList(
            "Anna Rosa", "Paolo Conti", "Davide Leone", "Chiara Valli", "Elisa Greco"));

    private static final ArrayList<ArrayList<String>> liste = new ArrayList<>(
            Arrays.asList(lista1, lista2, lista3));

    public MioThread(Socket s) {
        this.socket = s;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("BenveServer v1.2");
            do{
            String lista = in.readLine();

            if(lista.equals("1"))
            {
                out.println("OK");
                out.println("dammi un nominativo");
                String numNominativo = in.readLine();
                Integer num =Integer.parseInt(numNominativo);
                out.println(lista1.get(num));
            
            }
            if(lista.equals("2"))
            {
                out.println("OK");
                out.println("dammi un nominativo");
                String numNominativo = in.readLine();
                Integer num =Integer.parseInt(numNominativo);
                out.println(lista2.get(num));
            
            }
            if(lista.equals("3"))
            {
                out.println("OK");
                out.println("dammi un nominativo");
                String numNominativo = in.readLine();
                Integer num =Integer.parseInt(numNominativo);
                out.println(lista3.get(num));
            
            }
            else
            {
                out.println("KO");
            }
        }while(true);

            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
