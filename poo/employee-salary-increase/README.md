# Employee Salary Increase

## Sobre o exercício

O programa lê os dados de N funcionários (ID, nome e salário), garantindo que não existam IDs repetidos. Em seguida, solicita o ID de um funcionário e uma porcentagem para aumentar seu salário.

Como evolução do exercício inicial, o programa agora permite realizar aumentos salariais de vários funcionários na mesma execução. Após o primeiro aumento, o usuário pode continuar informando IDs e percentuais ou encerrar a operação. Ao final, exibe a lista atualizada de funcionários.

Se um ID informado não existir, o programa apresenta uma mensagem e permite continuar a operação.

## Conceitos praticados

- Programação orientada a objetos (POO)
- Encapsulamento
- Criação de classes e objetos
- Listas (`List` e `ArrayList`)
- Estruturas de repetição (`for`, `while` e `do-while`)
- Estruturas condicionais (`if/else`)
- Expressões lambda e Stream API
- Busca de elementos com `filter()` e `findFirst()`
- Conversão de caracteres com `Character.toLowerCase()`
- Sobrescrita do método `toString()`

## Como foi resolvido

Criei a classe `Employee` para representar cada funcionário, mantendo seus atributos privados. A alteração do salário é feita pelo método `increaseSalary()`, que aplica o percentual de aumento recebido.

Na classe `Program`, os funcionários são armazenados em uma lista. Antes de adicionar um funcionário, o método `hasId()` verifica se o ID já está cadastrado. Depois, o programa procura o funcionário pelo ID informado e, caso ele exista, realiza o aumento salarial.

A funcionalidade de múltiplos aumentos foi implementada com uma estrutura `do-while`. A cada repetição, o usuário pode informar outro funcionário e o percentual de aumento. A entrada é convertida para minúscula com `Character.toLowerCase()`, permitindo que tanto `y` quanto `Y` sejam aceitos.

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
