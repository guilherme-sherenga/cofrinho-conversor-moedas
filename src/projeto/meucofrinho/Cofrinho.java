package projeto.meucofrinho;

import java.util.ArrayList;

public class Cofrinho {

	// aqui, projetamos a lista que guardará todas as moedas
    ArrayList<Moeda> lista = new ArrayList<>();

    // adiciona a moeda no cofrinho
    public void adicionar(Moeda m) {
        lista.add(m);
    }

    // remove uma moeda, utilizando o índice
    public void remover(int index) {
    	
    	// verifica se o índice existe
        if (index >= 0 && index < lista.size()) {
            lista.remove(index);
            System.out.println("Moeda removida!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // aqui, lista todas as moedas do cofrinho
    public void listar() {
        if (lista.isEmpty()) {
            System.out.println("Cofrinho vazio!");
            return;
        }

        System.out.println("Moedas no cofrinho:");
        
        // mostra, aqui, cada moeda e seu índice
        for (int i = 0; i < lista.size(); i++) {
            System.out.print(i + " - ");
            lista.get(i).info();
        }
    }

    // aqui, soma todas as moedas convertidas para Real
    public double calcularTotal() {
        double total = 0;
        
        // e aqui usa polimorfismo: cada moeda é convertida do seu jeito
        for (Moeda m : lista) {
            total += m.converter();
        }
        return total;
    }
}