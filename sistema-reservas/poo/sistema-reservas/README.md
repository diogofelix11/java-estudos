# Sistema de Reservas

Este projeto foi desenvolvido como exercício de fixação dos conceitos de Programação Orientada a Objetos (POO) em Java.

A ideia foi criar um programa simples para cadastrar uma reserva de hotel, permitindo consultar as informações, estender o período da hospedagem e cancelar a reserva.

## Objetivo

Praticar a criação de classes e objetos, utilização de construtores, encapsulamento e métodos em Java.

## Conceitos praticados

- Criação de classes e objetos.
- Encapsulamento utilizando atributos privados.
- Construtores com parâmetros.
- Getters e setters.
- Utilização do modificador `final`.
- Criação e utilização de métodos.
- Validação de dados com estruturas de repetição e condicionais.
- Separação de responsabilidades entre as classes.

## Funcionamento

O programa permite:

- Informar o número do quarto e o nome do hóspede.
- Definir a quantidade inicial de dias da reserva.
- Consultar os dados da reserva.
- Estender o período da hospedagem, informando dias adicionais.
- Cancelar a reserva.

Também foram implementadas validações para impedir que o usuário informe uma quantidade inválida de dias adicionais.

## Aprendizados

Durante o desenvolvimento, pratiquei principalmente a organização do código e a separação de responsabilidades entre as classes.

Um dos pontos trabalhados foi deixar a classe `Reserva` responsável pelos dados e operações da reserva, enquanto a classe `Program` ficou responsável pela interação com o usuário e validação das entradas.
