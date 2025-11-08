public class Euro extends Moeda {
    public Euro(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * 6.2;
    }

    @Override
    public String info() {
        return "Euro";
    }
}
