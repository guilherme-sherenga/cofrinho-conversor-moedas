package projeto.meucofrinho;

public class Euro extends Moeda {

	// utilizei a conversão do euro do dia que fiz o trabalho, 26/11
    double taxa = 6.21;

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Euro: € " + valor);
    }

    // converte Euro para Real, utilizando a taxa
    @Override
    public double converter() {
        return valor * taxa;
    }
}