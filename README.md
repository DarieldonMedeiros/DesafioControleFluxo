# Desafio: Controle de Fluxo (DIO)

Aplicação Java simples para praticar controle de fluxo, leitura de entrada e tratamento de exceções com uma exceção personalizada (`ParametrosInvalidosException`).

## Estrutura do projeto

```bash
src/
  aplicacao/
    Contador.java
  excecoes/
    ParametrosInvalidosException.java
```

## Requisitos

- Java 17+ (funciona também em versões 8+; ajuste conforme seu ambiente)
- Opcional: IntelliJ IDEA ou VS Code com extensões Java

## Como funciona

- O programa lê dois inteiros do console: `parametroUm` e `parametroDois`.
- Se `parametroUm > parametroDois`, é lançada `ParametrosInvalidosException`.
- Caso contrário, realiza uma contagem do 1 até `parametroDois - parametroUm`, imprimindo cada passo.

## Exceção personalizada

A classe `ParametrosInvalidosException`:

- Estende `Exception` (checked exception) para forçar o tratamento no ponto de uso.
- Possui mensagem padrão descritiva.
- Disponibiliza construtores para mensagem customizada e causa encadeada.

Exemplo de uso no código:

```java
if (parametroUm > parametroDois) {
    throw new ParametrosInvalidosException();
}
```

## Possíveis melhorias

- Validar entradas não numéricas (usar `scanner.hasNextInt()` ou envolver parsing com tratamento de `InputMismatchException`).
- Internacionalização de mensagens.
- Testes unitários com JUnit para cobrir os cenários de erro e sucesso.

## Licença

Uso educacional.
