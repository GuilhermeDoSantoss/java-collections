# Java Collections – Guia Completo

O Java Collections Framework (JCF) é um conjunto de classes e interfaces que fornecem estruturas de dados eficientes e algoritmos para manipulação de conjuntos de objetos.

### 1️⃣ Collection

Interface raiz para todos os tipos de coleções, representando um grupo de objetos.

Principais funcionalidades: adicionar, remover, verificar e iterar elementos.

Não é usada diretamente, mas estendida por outras interfaces como List, Set e Queue.

### 2️⃣ List

Uma coleção ordenada, que permite elementos duplicados e acesso via índice.

Implementações comuns:

ArrayList → rápido para leitura, mais lento para inserção no meio.

LinkedList → bom para inserções/remoções frequentes.

Exemplo:

List<String> nomes = new ArrayList<>();
nomes.add("Ana");
nomes.add("Bruno");
System.out.println(nomes.get(0)); // Ana

### 3️⃣ Set

Uma coleção que não permite elementos duplicados.

Implementações comuns:

HashSet → não mantém ordem.

TreeSet → mantém elementos ordenados.

Exemplo:

Set<String> frutas = new HashSet<>();
frutas.add("Maçã");
frutas.add("Maçã"); // Ignorado
System.out.println(frutas.size()); // 1

### 4️⃣ Queue

Estrutura projetada para armazenar elementos antes do processamento, seguindo geralmente FIFO (First-In, First-Out).

Implementações comuns:

LinkedList (como fila)

PriorityQueue (ordena elementos com base em prioridade)

Exemplo:

Queue<String> fila = new LinkedList<>();
fila.add("Primeiro");
fila.add("Segundo");
System.out.println(fila.poll()); // Primeiro

### 5️⃣ Map

Armazena pares chave-valor, onde as chaves são únicas.

Implementações comuns:

HashMap → rápido, sem ordem.

TreeMap → ordena por chave.

Exemplo:

Map<String, Integer> estoque = new HashMap<>();
estoque.put("Caneta", 10);
estoque.put("Caderno", 5);
System.out.println(estoque.get("Caneta")); // 10

### 6️⃣ Generics

Permitem criar classes, interfaces e métodos que operam em tipos parametrizados, aumentando a segurança de tipo e eliminando casts explícitos.

Exemplo:

List<String> lista = new ArrayList<>();
lista.add("Java");
// lista.add(10); // Erro de compilação

### 7️⃣ Records (Java 14+)

São classes imutáveis e concisas para transportar dados.

Exemplo:

public record Pessoa(String nome, int idade) {}
Pessoa p = new Pessoa("João", 30);
System.out.println(p.nome()); // João

### 8️⃣ Stream API

Introduzida no Java 8, permite processamento funcional de coleções de forma declarativa.

Operações comuns: filter, map, reduce, collect.

Exemplo:

List<String> nomes = List.of("Ana", "Bruno", "Carlos");
nomes.stream()
     .filter(n -> n.startsWith("B"))
     .forEach(System.out::println); // Bruno

### 📌 Resumo Visual – Hierarquia Simplificada
Collection
 ├── List (ArrayList, LinkedList)
 ├── Set (HashSet, TreeSet)
 └── Queue (LinkedList, PriorityQueue)

Map (HashMap, TreeMap) – não estende Collection

### 🚀 Conclusão

O Java Collections Framework é um pilar essencial para qualquer desenvolvedor Java, fornecendo estruturas de dados e APIs para manipulação eficiente e expressiva de conjuntos de objetos.
