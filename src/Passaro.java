/**
 * Classe Passaro que herda de Animal
 * Demonstra Override (Sobrescrita) de métodos
 */
public class Passaro extends Animal {
    
    public Passaro(String nome) {
        super(nome);
    }
    
    // Sobrescrevendo o método emitirSom()
    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: Piu Piu! 🐦");
    }
    
    // Sobrescrevendo o método mover()
    @Override
    public void mover() {
        System.out.println(nome + " voa pelos céus! 🦅");
    }
    
    // Método específico de Passaro
    public void construirNinho() {
        System.out.println(nome + " está construindo um ninho! 🪺");
    }
}
