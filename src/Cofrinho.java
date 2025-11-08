import java.util.ArrayList;


public class Cofrinho {
    public ArrayList<Moeda> listaMoedas = new ArrayList<>();

    public void adicionar(int tipoMoeda, double valor) {
        //instancia um objeto com base na escolha e adiciona a lista
        if (tipoMoeda == 1) {
            Real real = new Real(valor);
            listaMoedas.add(real);

        } else if (tipoMoeda == 2) {
            Dolar dolar = new Dolar(valor);
            listaMoedas.add(dolar);
        } else if (tipoMoeda == 3) {
            Euro euro = new Euro(valor);
            listaMoedas.add(euro);
        }
    }

    public void remover(int tipoMoeda, double valor) {
        //verifica a classe do objeto e o valor para exclusão
        listaMoedas.removeIf(m ->
                (tipoMoeda == 1 && m instanceof Real && m.getValor() == valor) ||
                        (tipoMoeda == 2 && m instanceof Dolar && m.getValor() == valor) ||
                        (tipoMoeda == 3 && m instanceof Euro && m.getValor() == valor)
        );
    }

    public void listagemMoedas() {
        System.out.println("=================================================");
        System.out.println("Moedas adicionadas no cofrinho:");
        for (Moeda m : listaMoedas) {
            //pega a moeda e o valor da moeda
            double moeda = m.getValor();
            String tipo = m.info();

            // trata os dados para exibição
            System.out.print(tipo);
            System.out.print(' ');
            System.out.printf("%.2f%n", moeda);
        }
        System.out.println("=================================================");
    }

    public double totalConvertido() {
        double total = 0;
        //percorre a lista de moedas adicionadas ao cofrinho e retorna o valor convertido em reais
        for (Moeda m : listaMoedas) {
            double moedaConvertida = m.converterParaReal();
            total += moedaConvertida;
        }

        return total;
    }
}
