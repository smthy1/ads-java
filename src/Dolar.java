public class Dolar extends Moeda {
    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * 5.3;
    }

    @Override
    public String info() {
        return "Dolar";
    }
}
