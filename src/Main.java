import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;


public class Main{
    public static void main(String[] args){

        ArrayList<CuentaBancaria> cuentasBancarias = new ArrayList<>();

        cuentasBancarias.add(new CuentaBancaria("Vicente Aburto", 470000));
        cuentasBancarias.add(new CuentaBancaria("Alex Muñoz", 272000));
        cuentasBancarias.add(new CuentaBancaria("Fernanda Gomez", 475000));

        Banco banco1 = new Banco(cuentasBancarias);

        CuentaBancaria cuenta = banco1.buscarCuentaPorTitular("Alex Muñoz");

        if(cuenta != null){
            System.out.println("Saldo: " + cuenta.getSaldo());
        }else{
            System.out.println("Cuenta no encontrada");
        }

        try{
            FileWriter escritor = new FileWriter("mascotas.txt");
            escritor.write("Firulais\n");
            escritor.write("Michi\n");
            escritor.write("Rocky\n");

            escritor.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try{
            FileWriter escritor = new FileWriter("numeros.txt");

            for (int i = 10; i <= 50 ; i+=10) {
                escritor.write(String.valueOf(i) + "\n");
            }

            escritor.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        int acumulador;

        try{
            FileReader lector = new FileReader("numeros.txt");
            BufferedReader buffer = new BufferedReader(lector);

            String linea = buffer.readLine();

            acumulador = Integer.valueOf(linea);

            while(linea != null){
                System.out.println("Número leído: " + linea);

                acumulador += Integer.valueOf(linea);

                linea = buffer.readLine();
            }

            System.out.println(acumulador);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }






    }
}
