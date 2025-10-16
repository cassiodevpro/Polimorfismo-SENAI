/**
 * Classe Cachorro que herda de Animal
 * Demonstra Override (Sobrescrita) de métodos
 */
public class Cachorro extends Animal {
    
    public Cachorro(String nome) {
        super(nome);
    }
    
    // Sobrescrevendo o método emitirSom()
    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: Au Au! 🐕");
    }
    
    // Sobrescrevendo o método mover()
    @Override
    public void mover() {
        System.out.println(nome + " corre rapidamente com suas quatro patas! 🏃");
    }
    
    // Método específico de Cachorro
    public void abanarRabo() {
        System.out.println(nome + " está abanando o rabo alegremente! 🐾");
    }
}
