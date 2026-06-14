import java.util.ArrayList;

public class Banco {

    private ArrayList<CuentaBancaria> cuentas;

    public Banco(ArrayList<CuentaBancaria> cuentas) {
        this.cuentas = cuentas;
    }

    public void agregarCuenta(CuentaBancaria cuentaBancaria){
        cuentas.add(cuentaBancaria);
    }

    public void mostrarCuentas(){
        for (CuentaBancaria cuentaBancaria:cuentas){
            System.out.println("Titular: " + cuentaBancaria.getTitular());
            System.out.println("Saldo: " + cuentaBancaria.getSaldo());
        }
    }

    public CuentaBancaria buscarCuentaPorTitular(String titular){

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getTitular().equals(titular)){
                return cuentaBancaria;
            }
        }
        return null;
    }

    public void eliminarCuenta(String titular){

        for (int i = 0; i < cuentas.size(); i++) {
            if(cuentas.get(i).getTitular().equals(titular)){
                cuentas.remove(i);
                break;
            }
        }
    }

    public int contarCuentasConSaldoMayorA(int monto){
        int contadorCuentas = 0;

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getSaldo() > monto){
                contadorCuentas ++;
            }
        }
        System.out.println("Hay " + contadorCuentas + " cuentas con saldo mayor a : " + monto);
        return contadorCuentas;
    }

    public int sumaTodosSaldos(){

        int acumuladorSaldos = 0 ;

        for (CuentaBancaria cuentaBancaria:cuentas){
            acumuladorSaldos += cuentaBancaria.getSaldo();
        }

        return acumuladorSaldos;
    }

    public double promedioSaldos(){

        double promedioSaldos = (double) sumaTodosSaldos()/cuentas.size() ;

        return promedioSaldos;
    }

    public int cuentaConMenorSaldo(int monto){

        CuentaBancaria cuentaBancariaConMenorSaldo = cuentas.get(0);

        int contadorCuentas = 0;

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getSaldo() > monto){
                contadorCuentas ++;
            }
        }
        System.out.println("Hay " + contadorCuentas + " cuentas con saldo mayor a : " + monto);
        return contadorCuentas;
    }

    public boolean existeTitular(String titular){

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getTitular().equals(titular)){
                return true;
            }
        }
        return false;
    }

    public int contarSaldosPares(){
        int contadorCuentasPar = 0;

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getSaldo() % 2 == 0){
                contadorCuentasPar ++;
            }
        }
        return contadorCuentasPar;
    }

    public ArrayList<CuentaBancaria> obtenerCuentasConSaldoMayorA(int monto){

        ArrayList<CuentaBancaria> cuentasBancariasConSaldoMayorA = new ArrayList<>();

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getSaldo() > monto){
                cuentasBancariasConSaldoMayorA.add(cuentaBancaria);
            }
        }

        return cuentasBancariasConSaldoMayorA;
    }

    public ArrayList<String> obtenerTitulares(){

        ArrayList<String> cuentasBancariasTitulares = new ArrayList<>();

        for (CuentaBancaria cuentasBancaria:cuentas){
            cuentasBancariasTitulares.add(cuentasBancaria.getTitular());
        }

        return cuentasBancariasTitulares;
    }

    public void transferir(String origen, String destino, int monto){

        CuentaBancaria cuentaOrigen = buscarCuentaPorTitular(origen);
        CuentaBancaria cuentaDestino = buscarCuentaPorTitular(destino);

        //Verificacion de saldo
        if(cuentaOrigen.getSaldo() <= 0 || cuentaOrigen.getSaldo() < monto){
            System.out.println("No tienes saldo suficiente para transferir. Saldo disponible: " + cuentaOrigen.getSaldo());
        }else{
            cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);
            cuentaDestino.setSaldo(cuentaDestino.getSaldo() + monto);
        }
    }

    public int dineroTotalBanco(){

        return sumaTodosSaldos();
    }

    public CuentaBancaria cuentaConMayorSaldo(){

        CuentaBancaria cuentaConMayorSaldo = cuentas.get(0);

        for (CuentaBancaria cuentaaBancaria:cuentas){
            if(cuentaaBancaria.getSaldo()>= cuentaConMayorSaldo.getSaldo()){
                cuentaConMayorSaldo = cuentaaBancaria;
            }
        }
        return cuentaConMayorSaldo;
    }

    public CuentaBancaria cuentaConMenorSaldo(){

        CuentaBancaria cuentaConMenorSaldo = cuentas.get(0);

        for (CuentaBancaria cuentaaBancaria:cuentas){
            if(cuentaaBancaria.getSaldo() <= cuentaConMenorSaldo.getSaldo()){
                cuentaConMenorSaldo = cuentaaBancaria;
            }
        }
        return cuentaConMenorSaldo;
    }

    public ArrayList<CuentaBancaria> cuentasConSaldoPar(){

        ArrayList<CuentaBancaria> cuentasSaldoPar = new ArrayList<>();

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getSaldo() % 2 == 0){
                cuentasSaldoPar.add(cuentaBancaria);
            }
        }

        return cuentasSaldoPar;
    }

    public int cantidadTitularesQueEmpiezanCon(char letra){

        int contador = 0;

        for (CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getTitular().charAt(0) == letra){
                contador ++;
            }

        }

        return contador;
    }

    public CuentaBancaria buscarCuentaMasParecida(String texto){

        CuentaBancaria cuentaBancariaMasParecida = new CuentaBancaria("", 0);

        for(CuentaBancaria cuentaBancaria:cuentas){
            if(cuentaBancaria.getTitular().contains(texto)){
                cuentaBancariaMasParecida = cuentaBancaria;
                System.out.println(cuentaBancaria.getTitular());
            }
        }
        return  cuentaBancariaMasParecida;
    }
}
