# 📘 Polimorfismo em Java - SENAI

Projeto educacional para demonstrar os conceitos de **Polimorfismo** em Java, um dos quatro pilares fundamentais da Programação Orientada a Objetos (POO).

## 📌 O que é Polimorfismo?

**Polimorfismo** (do grego "muitas formas") é a capacidade de um objeto se comportar de diferentes maneiras dependendo do contexto. É um dos quatro pilares da Programação Orientada a Objetos, ao lado de:
- Encapsulamento
- Herança
- Abstração

### ✅ Vantagens do Polimorfismo

- **Código mais flexível e reutilizável**: Um mesmo método pode ter comportamentos diferentes
- **Facilidade de manutenção**: Alterações em classes específicas não afetam o código que usa a interface comum
- **Redução de acoplamento**: Classes podem interagir através de interfaces comuns sem conhecer detalhes de implementação
- **Extensibilidade**: Novas classes podem ser adicionadas sem modificar código existente

## 🧠 Tipos de Polimorfismo

Este projeto demonstra os dois principais tipos de polimorfismo em Java:

### 1️⃣ Polimorfismo de Sobrecarga (Overloading)

Ocorre quando **múltiplos métodos têm o mesmo nome**, mas com **parâmetros diferentes** (quantidade, tipo ou ordem).

**Características:**
- Acontece na mesma classe
- Resolvido em tempo de compilação (compile-time polymorphism)
- Também chamado de "polimorfismo estático"

**Exemplo:**
```java
public class Calculadora {
    public int somar(int a, int b) { return a + b; }
    public int somar(int a, int b, int c) { return a + b + c; }
    public double somar(double a, double b) { return a + b; }
}
```

### 2️⃣ Polimorfismo de Substituição (Override/Sobrescrita)

Ocorre quando uma **classe filha sobrescreve um método da classe pai**, fornecendo uma implementação específica.

**Características:**
- Acontece através de herança
- Resolvido em tempo de execução (runtime polymorphism)
- Também chamado de "polimorfismo dinâmico"
- Usa a anotação `@Override`

**Exemplo:**
```java
public class Animal {
    public void emitirSom() {
        System.out.println("Som genérico");
    }
}

public class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }
}
```

## 🗂️ Estrutura do Projeto

```
Polimorfismo-SENAI/
├── src/
│   ├── Main.java           # Classe principal com demonstrações
│   ├── Calculadora.java    # Exemplo de Overloading
│   ├── Animal.java         # Classe base para Override
│   ├── Cachorro.java       # Implementação específica
│   ├── Gato.java           # Implementação específica
│   └── Passaro.java        # Implementação específica
└── README.md               # Este arquivo
```

## 🚀 Como Executar

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior instalado
- Variável de ambiente JAVA_HOME configurada

### Compilar
```bash
cd src
javac *.java
```

### Executar
```bash
java Main
```

## 📖 O que você vai aprender

Ao executar este projeto, você verá demonstrações de:

1. **Sobrecarga (Overloading)**
   - Métodos com mesmo nome e parâmetros diferentes
   - Como o compilador escolhe qual método executar

2. **Sobrescrita (Override)**
   - Como classes filhas especializam comportamentos
   - Uso da anotação `@Override`
   - Herança e polimorfismo trabalhando juntos

3. **Polimorfismo em Runtime**
   - Array de objetos da classe pai contendo objetos de classes filhas
   - Como cada objeto executa sua própria implementação
   - O poder da programação orientada a interfaces

## 💡 Conceitos Importantes

### @Override
Anotação que indica que um método está sobrescrevendo um método da classe pai. Ajuda a prevenir erros e torna o código mais legível.

### Dynamic Method Dispatch
Mecanismo pelo qual Java determina qual método executar em tempo de execução, baseado no tipo real do objeto (não no tipo da referência).

### Upcasting
Conversão de uma referência de classe filha para classe pai:
```java
Animal animal = new Cachorro("Rex"); // Upcasting implícito
```

## 📚 Recursos Adicionais

- [Oracle Java Tutorials - Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)
- [Java Documentation](https://docs.oracle.com/en/java/)

## 👨‍💻 Autor

Projeto desenvolvido para fins educacionais no SENAI.

## 📄 Licença

Este projeto é livre para uso educacional.
