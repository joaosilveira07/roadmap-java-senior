package semana02.dia09;

public class Main {
    public static void main(String[] args){
        ContaCorrente09 c1 = new ContaCorrente09();
        ContaCorrente09 c2 = new ContaCorrente09();
        ContaCorrente09 c3 = new ContaCorrente09();

        c1.numero = 101;
        c2.numero = 102;
        c3.numero = 103;

        c1.saldo = 599;
        c2.saldo = 8234;
        c3.saldo = 3;


        Tributavel[] lista = {c1, c2, c3};
        for (Tributavel t : lista){
            t.calcularImposto();
        }
    }
}
