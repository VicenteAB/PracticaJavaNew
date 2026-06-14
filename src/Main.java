import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;


public class Main{
    public static void main(String[] args){

        try{
            FileWriter escritor = new FileWriter("edades.txt");
            escritor.write("25\n");
            escritor.write("18\n");
            escritor.write("32\n");
            escritor.write("40\n");
            escritor.write("19\n");

            escritor.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        int acumulador = 0;

        try{
            FileReader lector = new FileReader("edades.txt");
            BufferedReader buffer = new BufferedReader(lector);

            String linea = buffer.readLine();

            while(linea != null){
                System.out.println("Edad: " + linea);

                acumulador += Integer.valueOf(linea);

                linea = buffer.readLine();
            }

            buffer.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(acumulador);
    }
}
