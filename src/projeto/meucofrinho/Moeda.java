package projeto.meucofrinho;

// classe mãe abstrata, outras moedas vão herdar dela
public abstract class Moeda {

	// valor da moeda, sem conversão
    double valor;

    // construtor da moeda, vai receber o valor
    public Moeda(double valor) {
        this.valor = valor;
    }

    // método para mostrar informações da moeda, onde cada moeda implementará do seu jeito
    public abstract void info();

    // método que converte o valor da moeda para real
    public abstract double converter();
}