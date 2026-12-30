# Product Discount

## Sobre o exercício

O programa permite cadastrar produtos informando seus nomes e preços. Depois, o usuário escolhe um produto pelo nome e informa uma porcentagem de desconto. Se o produto for encontrado, o desconto é aplicado e, ao final, todos os produtos são exibidos com seus preços atualizados.

## Conceitos praticados

- Programação orientada a objetos (POO)
- Encapsulamento
- Criação de classes e objetos
- Listas (`List` e `ArrayList`)
- Estruturas de repetição (`for` e `for-each`)
- Métodos com retorno de objetos
- Expressões lambda e Stream API
- Busca de elementos com `filter()`, `findFirst()` e `orElse()`
- Sobrescrita do método `toString()`

## Como foi resolvido

Criei a classe `Product` para representar os produtos, mantendo os atributos privados. O método `discount()` calcula e aplica o desconto sobre o preço.

Na classe `Program`, os produtos são armazenados em uma lista. Para encontrar o produto escolhido, utilizei Stream API com `filter()` e `findFirst()`. O método `hasProduct()` retorna o próprio objeto encontrado ou `null`, permitindo aplicar o desconto diretamente ao produto correto.

## Estrutura do projeto

```text
product-discount/
├── README.md
└── src/
    ├── application/
    │   └── Program.java
    └── entities/
        └── Product.java
```
