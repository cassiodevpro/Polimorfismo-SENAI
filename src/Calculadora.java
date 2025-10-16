/**
 * Exemplo de Polimorfismo de Sobrecarga (Overloading)
 * 
 * A sobrecarga permite que múltiplos métodos tenham o mesmo nome,
 * mas com diferentes parâmetros (quantidade, tipo ou ordem).
 */
public class Calculadora {
    
    // Método para somar dois inteiros
    public int somar(int a, int b) {
        System.out.println("Somando dois inteiros: " + a + " + " + b);
        return a + b;
    }
    
    // Sobrecarga: somar três inteiros
    public int somar(int a, int b, int c) {
        System.out.println("Somando três inteiros: " + a + " + " + b + " + " + c);
        return a + b + c;
    }
    
    // Sobrecarga: somar dois números decimais
    public double somar(double a, double b) {
        System.out.println("Somando dois doubles: " + a + " + " + b);
        return a + b;
    }
    
    // Sobrecarga: concatenar strings (interpretando como "soma")
    public String somar(String a, String b) {
        System.out.println("Concatenando strings: " + a + " + " + b);
        return a + b;
    }
    
    // Demonstração de sobrecarga
    public void demonstrarSobrecarga() {
        System.out.println("\n=== POLIMORFISMO DE SOBRECARGA ===");
        System.out.println("Resultado: " + somar(5, 3));
        System.out.println("Resultado: " + somar(2, 3, 4));
        System.out.println("Resultado: " + somar(2.5, 3.7));
        System.out.println("Resultado: " + somar("Java", "Script"));
        System.out.println("==================================\n");
    }
}
