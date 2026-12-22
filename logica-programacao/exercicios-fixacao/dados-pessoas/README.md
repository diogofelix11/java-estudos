# Dados de Pessoas

Exercício desenvolvido em Java para praticar conceitos de lógica de programação e manipulação de vetores.

## Objetivo

Ler os dados de um grupo de pessoas, incluindo nome, idade e altura, e apresentar algumas informações calculadas a partir desses dados.

O programa deve:
- Calcular a altura média das pessoas.
- Calcular a porcentagem de pessoas com menos de 16 anos.
- Mostrar os nomes das pessoas que possuem menos de 16 anos.

## Conceitos praticados

- Vetores (Arrays).
- Estruturas de repetição (`for`).
- Estruturas condicionais (`if`).
- Contadores e acumuladores.
- Operações matemáticas.
- Casting de tipos (`int` para `double`).
- Entrada de dados com `Scanner`.
- Formatação de saída com `printf`.

## Como foi desenvolvido

Utilizei três vetores para armazenar os nomes, as idades e as alturas das pessoas.

Após a leitura dos dados, utilizei um acumulador para somar as alturas e calcular a média.

Em seguida, percorri o vetor de idades para contar quantas pessoas tinham menos de 16 anos e calcular sua porcentagem em relação ao total.

Por fim, realizei outra iteração para identificar e exibir os nomes correspondentes às pessoas menores de 16 anos.

## Estrutura do projeto

```text
dados-pessoas/
├── src/
│   └── Program.java
└── README.md
```