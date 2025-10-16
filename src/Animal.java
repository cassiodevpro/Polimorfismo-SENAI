/**
 * Classe base para demonstrar Polimorfismo de Substituição (Override)
 * 
 * Esta é a classe pai que define comportamentos comuns que podem
 * ser sobrescritos pelas classes filhas.
 */
public class Animal {
    protected String nome;
    
    public Animal(String nome) {
        this.nome = nome;
    }
    
    // Método que será sobrescrito nas classes filhas
    public void emitirSom() {
        System.out.println(nome + " está fazendo um som...");
    }
    
    // Método que será sobrescrito nas classes filhas
    public void mover() {
        System.out.println(nome + " está se movendo...");
    }
    
    // Método comum a todos os animais (não será sobrescrito)
    public void dormir() {
        System.out.println(nome + " está dormindo... ZzZzZ");
    }
    
    public String getNome() {
        return nome;
    }
}
