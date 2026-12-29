# Employee Salary Increase

## Sobre o exercício

O programa lê os dados de N funcionários (ID, nome e salário), garantindo que não existam IDs repetidos. Em seguida, solicita o ID de um funcionário e uma porcentagem para aumentar seu salário. Ao final, exibe a lista atualizada de funcionários.

Se o ID informado não existir, o programa apresenta uma mensagem e encerra a operação de aumento.

## Conceitos praticados

- Programação orientada a objetos (POO)
- Encapsulamento
- Criação de classes e objetos
- Listas (`List` e `ArrayList`)
- Estruturas de repetição (`for` e `while`)
- Expressões lambda e Stream API
- Busca de elementos com `filter()` e `findFirst()`
- Sobrescrita do método `toString()`

## Como foi resolvido

Criei a classe `Employee` para representar cada funcionário, mantendo seus atributos privados. A alteração do salário é feita pelo método `increaseSalary()`, que aplica o percentual de aumento recebido.

Na classe `Program`, os funcionários são armazenados em uma lista. Antes de adicionar um funcionário, o método `hasId()` verifica se o ID já está cadastrado. Depois, o programa procura o funcionário pelo ID informado e, caso ele exista, realiza o aumento salarial.

## Estrutura do projeto

```text
employee-salary-increase/
├── README.md
└── src/
    ├── application/
    │   └── Program.java
    └── entities/
        └── Employee.java
```
