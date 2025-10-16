/**
 * Classe principal para demonstrar os conceitos de Polimorfismo em Java
 * 
 * Este programa demonstra:
 * 1. Polimorfismo de Sobrecarga (Overloading)
 * 2. Polimorfismo de Substituição (Override/Sobrescrita)
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║     DEMONSTRAÇÃO DE POLIMORFISMO EM JAVA - SENAI     ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");
        
        // ===== PARTE 1: POLIMORFISMO DE SOBRECARGA (OVERLOADING) =====
        demonstrarSobrecarga();
        
        // ===== PARTE 2: POLIMORFISMO DE SUBSTITUIÇÃO (OVERRIDE) =====
        demonstrarSubstituicao();
        
        // ===== PARTE 3: POLIMORFISMO EM AÇÃO (Array de Animais) =====
        demonstrarPolimorfismoEmArray();
        
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║              FIM DA DEMONSTRAÇÃO                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }
    
    /**
     * Demonstra Polimorfismo de Sobrecarga (Overloading)
     * Múltiplos métodos com o mesmo nome, mas parâmetros diferentes
     */
    private static void demonstrarSobrecarga() {
        System.out.println("┌───────────────────────────────────────────────────────┐");
        System.out.println("│  1️⃣  POLIMORFISMO DE SOBRECARGA (OVERLOADING)        │");
        System.out.println("└───────────────────────────────────────────────────────┘");
        System.out.println("→ Mesmo nome de método, parâmetros diferentes\n");
        
        Calculadora calc = new Calculadora();
        calc.demonstrarSobrecarga();
    }
    
    /**
     * Demonstra Polimorfismo de Substituição (Override)
     * Métodos da classe pai sobrescritos nas classes filhas
     */
    private static void demonstrarSubstituicao() {
        System.out.println("┌───────────────────────────────────────────────────────┐");
        System.out.println("│  2️⃣  POLIMORFISMO DE SUBSTITUIÇÃO (OVERRIDE)         │");
        System.out.println("└───────────────────────────────────────────────────────┘");
        System.out.println("→ Métodos da classe pai sobrescritos nas classes filhas\n");
        
        // Criando objetos específicos
        Cachorro rex = new Cachorro("Rex");
        Gato mimi = new Gato("Mimi");
        Passaro piu = new Passaro("Piu");
        
        System.out.println("--- Cachorro ---");
        rex.emitirSom();
        rex.mover();
        rex.abanarRabo();
        rex.dormir();
        
        System.out.println("\n--- Gato ---");
        mimi.emitirSom();
        mimi.mover();
        mimi.arranhar();
        mimi.dormir();
        
        System.out.println("\n--- Pássaro ---");
        piu.emitirSom();
        piu.mover();
        piu.construirNinho();
        piu.dormir();
        
        System.out.println();
    }
    
    /**
     * Demonstra o poder do polimorfismo usando um array de Animal
     * Cada objeto se comporta de acordo com sua classe real (runtime polymorphism)
     */
    private static void demonstrarPolimorfismoEmArray() {
        System.out.println("┌───────────────────────────────────────────────────────┐");
        System.out.println("│  3️⃣  POLIMORFISMO EM AÇÃO (Runtime Polymorphism)     │");
        System.out.println("└───────────────────────────────────────────────────────┘");
        System.out.println("→ Array de Animal contendo objetos de diferentes tipos\n");
        
        // Array de Animal que pode conter qualquer subclasse
        Animal[] animais = new Animal[3];
        animais[0] = new Cachorro("Bolt");
        animais[1] = new Gato("Garfield");
        animais[2] = new Passaro("Tweety");
        
        System.out.println("Iterando sobre o array de animais:");
        System.out.println("(Cada animal responde de forma diferente!)\n");
        
        for (int i = 0; i < animais.length; i++) {
            System.out.println("Animal " + (i + 1) + ": " + animais[i].getNome());
            animais[i].emitirSom();
            animais[i].mover();
            animais[i].dormir();
            System.out.println();
        }
        
        System.out.println("💡 Observe: Mesmo declarados como Animal[], cada objeto");
        System.out.println("   executa o método da sua classe específica (polimorfismo)!");
    }
}
