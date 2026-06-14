public class CuentaBancaria {

    private String titular;
    private int saldo;

    public CuentaBancaria(String titular, int saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldo(int saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void depositar(int deposito) {
        saldo += deposito;
        System.out.println("Nuevo saldo: " + saldo);
    }

    public void retirar(int retiro) throws Exception {

        if(retiro > saldo){
            throw new Exception("No puedes retirar mas del saldo disponible: " + saldo);
        }else{
            saldo -= retiro;
            System.out.println("Retiro exitoso, saldo restante: " + saldo);
        }

    }

    public void transferir (CuentaBancaria cuentaBancariaDestino, int monto) throws Exception{

        if(monto > saldo){
            throw new Exception("No puedes transferir mas del saldo disponible: " + saldo);
        }else{
            int saldoCuentaDestino = cuentaBancariaDestino.getSaldo();
            int nuevoSaldoCuentaDestino = saldoCuentaDestino + monto;

            cuentaBancariaDestino.setSaldo(nuevoSaldoCuentaDestino);
            saldo = getSaldo()-monto;

            System.out.println("Deposito exitosos, sadlo restante: " + saldo);
        }
    }

    public void mostrarSaldo() {
        System.out.println("El saldo es: " + saldo);
    }

    public void add() {
    }
}
