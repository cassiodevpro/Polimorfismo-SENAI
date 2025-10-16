# 📘 Aula: Polimorfismo em Java

## 📌 O que é Polimorfismo?

**Polimorfismo** é um dos quatro pilares da Programação Orientada a Objetos (POO), ao lado de encapsulamento, herança e abstração.

O termo significa "muitas formas", e na prática, **permite que objetos de diferentes classes sejam tratados como objetos de uma superclasse comum**.

### ✅ Vantagens:
- Código mais flexível e reutilizável.
- Facilidade de manutenção.
- Redução de acoplamento entre classes.

## 🧠 Tipos de Polimorfismo

1. **Polimorfismo de Sobrecarga (Overloading)**  
   - Vários métodos com o mesmo nome, mas com diferentes assinaturas (parâmetros).
   - Resolvido em tempo de compilação.

2. **Polimorfismo de Substituição (Override / Sobrescrita)**  
   - Uma subclasse redefine o comportamento de um método da superclasse.
   - Resolvido em tempo de execução (dinâmico).

---

## 💻 Exemplo Prático em Java

Vamos criar um exemplo com as classes `Animal`, `Cachorro` e `Gato` para mostrar o polimorfismo por sobrescrita:

```java
// Superclasse
class Animal {
    public void emitirSom() {
        System.out.println("O animal faz um som.");
    }
}

// Subclasse 1
class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("O cachorro late.");
    }
}

// Subclasse 2
class Gato extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("O gato mia.");
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {
        Animal meuAnimal1 = new Cachorro(); // Polimorfismo
        Animal meuAnimal2 = new Gato();     // Polimorfismo

        meuAnimal1.emitirSom(); // Saída: O cachorro late.
        meuAnimal2.emitirSom(); // Saída: O gato mia.
    }
}
