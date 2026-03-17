package projeto.meucofrinho;

// classe que representa a moeda Real
public class Real extends Moeda {

	// aqui, o construtor da classe Real
    public Real(double valor) {
        super(valor);
    }

    // mostra info da moeda, Override para que o Java possa compilar utilizando o mesmo método
    @Override
    public void info() {
        System.out.println("Real: R$ " + valor);
    }

    // Real já está convertido, então só retorna o valor mesmo
    @Override
    public double converter() {
        return valor;
    }
}	