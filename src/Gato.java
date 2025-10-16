/**
 * Classe Gato que herda de Animal
 * Demonstra Override (Sobrescrita) de métodos
 */
public class Gato extends Animal {
    
    public Gato(String nome) {
        super(nome);
    }
    
    // Sobrescrevendo o método emitirSom()
    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: Miau Miau! 🐈");
    }
    
    // Sobrescrevendo o método mover()
    @Override
    public void mover() {
        System.out.println(nome + " anda silenciosamente como um felino! 🐾");
    }
    
    // Método específico de Gato
    public void arranhar() {
        System.out.println(nome + " está arranhando o sofá! 😼");
    }
}
