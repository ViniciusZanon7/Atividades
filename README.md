Aperfeiçoando em Java

Este repositório foi criado exclusivamente para fins de estudo e fixação dos conceitos fundamentais da linguagem Java, evoluindo desde a lógica básica até os recursos do Java Moderno.

Tecnologias Utilizadas
Java 17+
Conceitos: Programação Orientada a Objetos (POO) e Programação Funcional

---

Estrutura do Repositório e Conceitos Aprendidos

Aqui está o mapa dos conceitos que pratiquei e onde os códigos estão localizados:

1. Lógica Fundamental e Sintaxe
Variáveis e Tipos Primitivos: Estudo sobre o espaço de memória RAM (Stack) e os 8 tipos primitivos (`int`, `double`, `boolean`, `char`, etc.).
Estruturas Condicionais: Diferença prática entre o uso de `if/else` (para faixas de valores) e `switch` (para valores exatos).
Operadores Lógicos: Aplicação prática de `&&` (E), `||` (OU) e `!` (NÃO) para combinar condições.
Loops e Laços de Repetição: Controle de fluxos repetitivos com `while` e `for`.

2. Interatividade e Coleções (`/ExercitandoCollections` e `/ConhecendoStreams`)
Scanner: Captura e tratamento de dados digitados pelo usuário no teclado.
Arrays vs Listas (`ArrayList`): Entendimento de estruturas de tamanho fixo versus listas dinâmicas.
Sets (`HashSet`): Coleções que barram elementos duplicados automaticamente.
Maps (`HashMap`): Estrutura de Chave/Valor para buscas rápidas (simulando um estoque de loja).
Streams: Processamento declarativo de dados usando `.stream()`, `.filter()` e `.toList()`.

3. Orientação a Objetos Avançada (`/CriandoObjetos`)
Classes e Objetos: Criação de moldes (Classes) para instanciar objetos reais com a palavra-chave `new`.
Encapsulamento: Proteção de dados alterando atributos para `private` e criando os métodos de acesso `Getters` e `Setters`.
Herança: Reutilização de código usando `extends` e repasse de parâmetros com `super()`.
Polimorfismo: Capacidade de tratar objetos filhos (`Livro`, `Eletronico`) através do tipo genérico da classe mãe (`Produto`).
Sobrescrita (`@Override`): Modificação do comportamento de métodos herdados.
Interfaces: Criação de contratos de comportamento com `interface` e `implements`.

4. Java Moderno e Robustez (`/ConhecendoLambda` e `/testeExceptions`)
Tratamento de Exceções (`try-catch-finally`): Proteção do sistema contra travamentos externos (como o usuário digitar letras no lugar de números).
Expressões Lambda (`->`): Criação de métodos anônimos de sintaxe curta baseados no conceito de "pega esse dado e faz aquela ação".

---

Como Executar os Códigos
Cada classe possui o seu próprio método `public static void main`, funcionando de forma independente. Para testar:
1. Abra a classe desejada no seu ambiente de desenvolvimento (VS Code / IntelliJ).
2. Execute o arquivo (`Run`).
