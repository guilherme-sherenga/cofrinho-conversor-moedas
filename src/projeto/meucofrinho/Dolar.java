package projeto.meucofrinho;

// classe que representa a moeda Dólar
public class Dolar extends Moeda {

    // utilizei a conversão do dólar do dia que fiz o trabalho, dia 26/11
    double taxa = 5.38;

    public Dolar(double valor) {
        super(valor);
    }

    // mostra informação da moeda
    @Override
    public void info() {
        System.out.println("Dólar: US$ " + valor);
    }

    // converte o Dólar para Real, usando a taxa
    @Override
    public double converter() {
        return valor * taxa;
    }
}