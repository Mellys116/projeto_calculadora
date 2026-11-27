# Projeto Calculadora — Módulo Financeiro (FinançApp)

## Descrição do Projeto
Módulo básico de cálculos matemáticos desenvolvido em Java para o aplicativo **FinançApp**, responsável por dar suporte a funcionalidades como cálculo de orçamento mensal, divisão de despesas e projeções financeiras.

## Objetivo da Atividade
Aplicar práticas reais de engenharia e qualidade de software, abrangendo testes unitários, tratamento de erros, refatoração de código, documentação técnica com JavaDoc e controle de versão com branches no GitHub.

## Tecnologias Utilizadas
* **Linguagem:** Java (JDK)
* **Documentação:** JavaDoc
* **Versionamento:** Git e GitHub
* **IDE:** Visual Studio Code

## Explicação das Operações
A classe `Calculadora` expõe o método `calc(int primeiroNumero, int segundoNumero, String operacao)` suportando:
* **Soma (`+`):** Retorna a adição entre dois números inteiros.
* **Subtração (`-`):** Retorna a diferença entre o primeiro e o segundo número.
* **Multiplicação (`*`):** Retorna o produto entre os dois operandos.
* **Divisão (`/`):** Retorna o quociente decimal (`double`) entre os operandos, bloqueando divisões por zero com `ArithmeticException`.
* **Tratamento de Erros:** Operadores nulos, vazios ou desconhecidos lançam `IllegalArgumentException` sem interromper a execução do programa.

## Execução dos Testes Unitários
Demonstração da execução da classe `TesteCalculadora`, exibindo entradas utilizadas, resultado esperado e resultado obtido para todas as operações obrigatórias, divisão por zero e operação inválida:

![Execução dos Testes Unitários](prints/testes.png)

## Documentação JavaDoc
Documentação técnica HTML gerada automaticamente na pasta `/docs` a partir das anotações `@author`, `@version`, `@param`, `@return` e `@throws`:

![Documentação JavaDoc](prints/javadoc.png)

## Link do Repositório
* **Repositório GitHub:** [https://github.com/SEU-USUARIO-REAL/projeto_calculadora](https://github.com/SEU-USUARIO-REAL/projeto_calculadora)