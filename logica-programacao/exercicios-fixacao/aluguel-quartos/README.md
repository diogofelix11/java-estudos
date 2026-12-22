# Exercício: Aluguel de Quartos

## Objetivo

Desenvolver um programa para gerenciar o aluguel de dez quartos de um pensionato, identificados pelos números de 0 a 9.

O programa recebe a quantidade de estudantes que irão alugar quartos e, para cada estudante, solicita o nome, o e-mail e o número do quarto escolhido.

Ao final, exibe um relatório com todos os quartos ocupados, organizados em ordem crescente de número.

## Conceitos praticados

- Vetores (arrays) de objetos;
- Instanciação de objetos;
- Construtores;
- Encapsulamento;
- Métodos getters e setters;
- Estrutura de repetição `for`;
- Estrutura condicional `if`;
- Manipulação de dados com `Scanner`;
- Verificação de posições vazias em arrays (`null`).

## Como foi desenvolvido

Foi criada a classe `Rent`, responsável por armazenar as informações de cada estudante: nome, e-mail e número do quarto. A classe possui um construtor para inicializar esses dados e métodos getters e setters para acessar e modificar os atributos.

Na classe `Program`, foi criado um vetor de dez posições do tipo `Rent`, representando os quartos disponíveis no pensionato.

O programa solicita a quantidade de estudantes e realiza o cadastro de cada um. Conforme o número do quarto escolhido, um novo objeto `Rent` é instanciado e armazenado diretamente na posição correspondente do vetor.

Por fim, o programa percorre todas as posições do vetor e verifica quais estão ocupadas. As posições que possuem objetos cadastrados são exibidas no relatório final, enquanto as posições vazias são ignoradas.

## Estrutura do projeto

- `application/Program.java`: contém a execução principal do programa e a lógica de cadastro e consulta dos quartos.
- `entities/Rent.java`: classe responsável por representar os dados de cada aluguel.